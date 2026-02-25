package com.dansmultipro.TMS.service.unit;

import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.constant.RoleEnum;
import com.dansmultipro.TMS.constant.StatusTicket;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.ticket.CreateTicketRequestDto;
import com.dansmultipro.TMS.dto.ticketmessage.CreateTicketMessageRequestDto;
import com.dansmultipro.TMS.model.*;
import com.dansmultipro.TMS.pojo.AuthorizationPojo;
import com.dansmultipro.TMS.repository.*;
import com.dansmultipro.TMS.service.PrincipalService;
import com.dansmultipro.TMS.service.impl.TicketServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketService {

    @Mock
    private TicketRepository ticketRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private TicketStatusRepository ticketStatusRepository;
    @Mock
    private HistoryTicketRepository historyTicketRepository;
    @Mock
    private TicketMessageRepository ticketMessageRepository;
    @Mock
    private PrincipalService principalService;

    @InjectMocks
    private TicketServiceImpl ticketService;

    private UUID userId;
    private UUID productId;

    @BeforeEach
    void setup() {
        ticketService.setPrincipalService(principalService);

        userId = UUID.randomUUID();
        productId = UUID.randomUUID();

        when(principalService.getPrincipal()).thenReturn(new AuthorizationPojo(userId.toString()));
    }

    private User mockCustomer() {
        User u = new User();
        u.setId(userId);
        u.setEmail("cust@mail.com");
        u.setFullName("Customer");
        Role role = new Role();
        role.setCode(RoleEnum.CUST.toString());
        u.setRole(role);
        return u;
    }

    private TicketStatus mockStatus(String code) {
        TicketStatus s = new TicketStatus();
        s.setCode(code);
        s.setName(code);
        return s;
    }

    @Test
    void shouldCreateTicket_whenDataValid() {

        CreateTicketRequestDto dto = new CreateTicketRequestDto();
        dto.setTitle("Issue Login");
        dto.setDescription("Cannot login");
        dto.setProductId(productId);

        User customer = mockCustomer();
        Mockito.when(userRepository.findById(userId)).thenReturn(Optional.of(customer));

        Product product = new Product();
        product.setId(productId);
        product.setName("Product A");
        Mockito.when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        TicketStatus openStatus = mockStatus(StatusTicket.OPEN.name());
        Mockito.when(ticketStatusRepository.findByCode(StatusTicket.OPEN.name())).thenReturn(Optional.of(openStatus));

        Mockito.when(ticketRepository.save(any(Ticket.class))).thenAnswer(Mockito.any());
        Mockito.when(historyTicketRepository.save(any())).thenAnswer(Mockito.any());

        CreateResponseDto response = ticketService.createTicket(dto);

        Assertions.assertEquals(Message.CREATED.getMsg(), response.getMassage());

        Mockito.verify(principalService, atLeastOnce()).getPrincipal();
        Mockito.verify(userRepository, Mockito.atLeast(1)).findById(userId);
        Mockito.verify(productRepository, Mockito.atLeast(1)).findById(productId);
        Mockito.verify(ticketStatusRepository, Mockito.atLeast(1)).findByCode(StatusTicket.OPEN.name());
        Mockito.verify(ticketRepository, Mockito.atLeast(1)).save(any());
        Mockito.verify(historyTicketRepository, Mockito.atLeast(1)).save(any());
    }

    @Test
    void shouldUpdateStatus_whenValidTransition() {
        Ticket ticket = new Ticket();
        ticket.setId(UUID.randomUUID());
        ticket.setTicketStatus(mockStatus(StatusTicket.OPEN.name()));
        ticket.setCustomer(mockCustomer());

        Mockito.when(ticketRepository.findById(ticket.getId())).thenReturn(Optional.of(ticket));
        TicketStatus resolvedStatus = mockStatus(StatusTicket.RESOLVED.name());
        Mockito.when(ticketStatusRepository.findByCode(StatusTicket.RESOLVED.name()))
                .thenReturn(Optional.of(resolvedStatus));
        Mockito.when(ticketRepository.save(any(Ticket.class))).thenAnswer(Mockito.any());
        Mockito.when(historyTicketRepository.save(any())).thenAnswer(Mockito.any());

        UpdateResponseDto response = ticketService.updateStatus(ticket.getId(), StatusTicket.RESOLVED.name());

        Assertions.assertEquals(Message.UPDATED.getMsg(), response.getMessage());
        Mockito.verify(ticketRepository, Mockito.atLeast(1)).save(any());
        Mockito.verify(historyTicketRepository, Mockito.atLeast(1)).save(any());
    }

    @Test
    void shouldCreateMessage_whenValid() {
        UUID ticketId = UUID.randomUUID();
        Ticket ticket = new Ticket();
        ticket.setId(ticketId);
        ticket.setCustomer(mockCustomer());

        Mockito.when(ticketRepository.findById(ticketId)).thenReturn(Optional.of(ticket));

        User currentUser = mockCustomer();
        Mockito.when(userRepository.findById(userId)).thenReturn(Optional.of(currentUser));

        Mockito.when(ticketMessageRepository.save(any())).thenAnswer(Mockito.any());

        CreateTicketMessageRequestDto request = new CreateTicketMessageRequestDto();
        request.setMessage("Hello world");

        CreateResponseDto response = ticketService.createMessage(ticketId, request);

        Assertions.assertEquals(Message.CREATED.getMsg(), response.getMassage());
        Mockito.verify(ticketMessageRepository, Mockito.atLeast(1)).save(any());
        Mockito.verify(principalService, atLeastOnce()).getPrincipal();
    }

}
