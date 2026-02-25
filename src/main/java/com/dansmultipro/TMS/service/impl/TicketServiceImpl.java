package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.config.RabbitConfig;
import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.constant.RoleEnum;
import com.dansmultipro.TMS.constant.StatusTicket;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.email.EmailNotificationDto;
import com.dansmultipro.TMS.dto.ticket.CreateTicketRequestDto;
import com.dansmultipro.TMS.dto.ticket.TicketResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.CreateTicketMessageRequestDto;
import com.dansmultipro.TMS.dto.ticketmessage.TicketMessageResponseDto;
import com.dansmultipro.TMS.dto.ticketmessage.UpdateTicketMessageRequestDto;
import com.dansmultipro.TMS.exception.DataMismatchException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.*;
import com.dansmultipro.TMS.repository.*;
import com.dansmultipro.TMS.service.EmailService;
import com.dansmultipro.TMS.service.TicketService;
import jakarta.transaction.Transactional;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TicketServiceImpl extends BaseEntityService implements TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final TicketStatusRepository ticketStatusRepository;
    private final HistoryTicketRepository historyTicketRepository;
    private final TicketMessageRepository ticketMessageRepository;
    private final PicCustomerRepository picCustomerRepository;
    private final EmailService emailService;

    @Autowired
    public TicketServiceImpl(
            TicketRepository ticketRepository,
            UserRepository userRepository,
            ProductRepository productRepository,
            TicketStatusRepository ticketStatusRepository,
            HistoryTicketRepository historyTicketRepository,
            TicketMessageRepository ticketMessageRepository,
            PicCustomerRepository picCustomerRepository,
            EmailService emailService) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.ticketStatusRepository = ticketStatusRepository;
        this.historyTicketRepository = historyTicketRepository;
        this.ticketMessageRepository = ticketMessageRepository;
        this.picCustomerRepository = picCustomerRepository;
        this.emailService = emailService;
    }

    @Override
    public List<TicketResponseDto> getAll() {
        return ticketRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Cacheable(value = "t_companies", key = "'all'")
    public TicketResponseDto getById(UUID id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        return toResponse(ticket);
    }

    @Override
    @CacheEvict(value = "t_companies", allEntries = true)
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto createTicket(CreateTicketRequestDto request) {

        User customer = getCurrentUser();
        if (!customer.getRole().getCode().equalsIgnoreCase(RoleEnum.CUST.toString())) {
            throw new DataMismatchException("Only customer can create ticket");
        }

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new NotFoundException("Product not found"));

        TicketStatus openStatus = ticketStatusRepository
                .findByCode(StatusTicket.OPEN.toString())
                .orElseThrow(() -> new NotFoundException("OPEN status not found"));

        Ticket ticket = new Ticket();
        ticket.setCode(generateTicketCode(20));
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setCustomer(customer);
        ticket.setProduct(product);
        ticket.setTicketStatus(openStatus);

        Ticket saved = ticketRepository.save(create(ticket));

        saveHistory(saved, openStatus);
        sendTicketCreatedEmail(saved);

        return new CreateResponseDto(Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto updateStatus(UUID ticketId, String statusCode) {

        Ticket ticket = getTicket(ticketId);

        TicketStatus newStatus = ticketStatusRepository
                .findByCode(statusCode)
                .orElseThrow(() -> new NotFoundException("Invalid ticket status"));

        validateStatusTransition(ticket.getTicketStatus(), newStatus);

        ticket.setTicketStatus(newStatus);
        Ticket updated = ticketRepository.save(update(ticket));

        saveHistory(updated, newStatus);
        sendTicketStatusEmail(updated);

        return new UpdateResponseDto(Message.UPDATED.getMsg());
    }

    @Override
    public List<TicketMessageResponseDto> getAllByTicketId(UUID ticketId) {

        getTicket(ticketId);

        return ticketMessageRepository.findByTicketId(ticketId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public CreateResponseDto createMessage(UUID ticketId, CreateTicketMessageRequestDto request) {

        Ticket ticket = getTicket(ticketId);
        User user = getCurrentUser();

        TicketMessage message = new TicketMessage();
        message.setTicket(ticket);
        message.setUser(user);
        message.setMessage(request.getMessage());

        ticketMessageRepository.save(create(message));
        sendTicketReplyEmail(ticket, request.getMessage());

        return new CreateResponseDto(message.getId(), Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto updateMessage(
            UUID ticketId,
            UUID messageId,
            UpdateTicketMessageRequestDto request) {

        TicketMessage message = ticketMessageRepository
                .findByIdAndTicketId(messageId, ticketId)
                .orElseThrow(() -> new NotFoundException("Ticket message not found"));

        message.setMessage(request.getMessage());
        ticketMessageRepository.save(update(message));

        return new UpdateResponseDto(Message.UPDATED.getMsg());
    }

    private void validateStatusTransition(TicketStatus current, TicketStatus target) {

        if ((current.getCode().equals(StatusTicket.OPEN.name()) || current.getCode().equals(StatusTicket.REOPEN.name()))
                && target.getCode().equals(StatusTicket.OPEN.name())) {
            throw new DataMismatchException("Ticket already OPEN or REOPEN");
        }

        if (current.getCode().equals(StatusTicket.RESOLVED.name())
                && target.getCode().equals(StatusTicket.OPEN.name())) {
            throw new DataMismatchException("Resolved ticket cannot be opened");
        }

        if (!current.getCode().equals(StatusTicket.CLOSED.name())
                && target.getCode().equals(StatusTicket.REOPEN.name())){
            throw new DataMismatchException("Ticket cannot be reopened");
        }

    }


    private void sendTicketCreatedEmail(Ticket ticket) {

        EmailNotificationDto dto = new EmailNotificationDto();
        dto.setSubject("New Ticket " + ticket.getCode());
        dto.setContent("Ticket created: " + ticket.getTitle());
        dto.setRecipients(getCustomerAndPicEmails(ticket));

        handleTicketCreated(dto);
    }

    private void sendTicketStatusEmail(Ticket ticket) {

        EmailNotificationDto dto = new EmailNotificationDto();
        dto.setSubject("Ticket Status Updated " + ticket.getCode());
        dto.setContent("New status: " + ticket.getTicketStatus().getName());
        dto.setRecipients(getCustomerAndPicEmails(ticket));

        handleTicketStatusUpdated(dto);
    }

    private void sendTicketReplyEmail(Ticket ticket, String message) {

        EmailNotificationDto dto = new EmailNotificationDto();
        dto.setSubject("Ticket Reply " + ticket.getCode());
        dto.setContent(message);
        dto.setRecipients(getCustomerAndPicEmails(ticket));

        handleTicketReply(dto);
    }

    private List<String> getCustomerAndPicEmails(Ticket ticket) {

        Set<String> emails = new HashSet<>();
        emails.add(ticket.getCustomer().getEmail());

        picCustomerRepository.findPicsByCustomerId(ticket.getCustomer().getId())
                .forEach(pic -> {
                    if (pic.getEmail() != null) {
                        emails.add(pic.getEmail());
                    }
                });

        return new ArrayList<>(emails);
    }


    private Ticket getTicket(UUID id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
    }

    private User getCurrentUser() {

        return userRepository.findById(
                UUID.fromString(principalService.getPrincipal().getId())
        ).orElseThrow(() -> new NotFoundException("User not found"));
    }

    private void saveHistory(Ticket ticket, TicketStatus status) {
        HistoryTicket history = new HistoryTicket();
        history.setTicket(ticket);
        history.setTicketStatus(status);
        var saved = historyTicketRepository.save(create(history));
    }

    private TicketResponseDto toResponse(Ticket ticket) {
        TicketResponseDto dto = new TicketResponseDto();
        dto.setId(ticket.getId());
        dto.setTitle(ticket.getTitle());
        dto.setDescription(ticket.getDescription());
        dto.setUserId(ticket.getCustomer().getId());
        dto.setUserName(ticket.getCustomer().getFullName());
        dto.setProductId(ticket.getProduct().getId());
        dto.setProductName(ticket.getProduct().getName());
        dto.setStatusName(ticket.getTicketStatus().getName());
        return dto;
    }

    private TicketMessageResponseDto toResponse(TicketMessage entity) {
        TicketMessageResponseDto dto = new TicketMessageResponseDto();
        dto.setId(entity.getId());
        dto.setMessage(entity.getMessage());
        dto.setTicketId(entity.getTicket().getId());
        dto.setUserId(entity.getUser().getId());
        dto.setUserName(entity.getUser().getFullName());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }

    private String generateTicketCode(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }


    @RabbitListener(queues = RabbitConfig.EMAIL_QUEUE_TICKET_CREATED)
    private void handleTicketCreated(EmailNotificationDto dto) {
        emailService.send(dto.getRecipients(), dto.getSubject(), dto.getContent());
    }

    @RabbitListener(queues = RabbitConfig.EMAIL_QUEUE_TICKET_STATUS)
    private void handleTicketStatusUpdated(EmailNotificationDto dto) {
        emailService.send(dto.getRecipients(), dto.getSubject(), dto.getContent());
    }

    @RabbitListener(queues = RabbitConfig.EMAIL_QUEUE_TICKET_REPLY)
    private void handleTicketReply(EmailNotificationDto dto) {
        emailService.send(dto.getRecipients(), dto.getSubject(), dto.getContent());
    }
}
