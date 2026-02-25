package com.dansmultipro.TMS.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EMAIL_EX_TICKET_CREATED = "email.ticket.created.exchange";
    public static final String EMAIL_QUEUE_TICKET_CREATED = "email.ticket.created.queue";
    public static final String EMAIL_KEY_TICKET_CREATED = "email.ticket.created.key";

    public static final String EMAIL_EX_TICKET_STATUS = "email.ticket.status.exchange";
    public static final String EMAIL_QUEUE_TICKET_STATUS = "email.ticket.status.queue";
    public static final String EMAIL_KEY_TICKET_STATUS = "email.ticket.status.key";

    public static final String EMAIL_EX_TICKET_REPLY = "email.ticket.reply.exchange";
    public static final String EMAIL_QUEUE_TICKET_REPLY = "email.ticket.reply.queue";
    public static final String EMAIL_KEY_TICKET_REPLY = "email.ticket.reply.key";

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public DirectExchange ticketCreatedExchange() {
        return new DirectExchange(EMAIL_EX_TICKET_CREATED);
    }

    @Bean
    public DirectExchange ticketStatusExchange() {
        return new DirectExchange(EMAIL_EX_TICKET_STATUS);
    }

    @Bean
    public DirectExchange ticketReplyExchange() {
        return new DirectExchange(EMAIL_EX_TICKET_REPLY);
    }

    @Bean
    public Queue ticketCreatedQueue() {
        return QueueBuilder.durable(EMAIL_QUEUE_TICKET_CREATED).build();
    }

    @Bean
    public Queue ticketStatusQueue() {
        return QueueBuilder.durable(EMAIL_QUEUE_TICKET_STATUS).build();
    }

    @Bean
    public Queue ticketReplyQueue() {
        return QueueBuilder.durable(EMAIL_QUEUE_TICKET_REPLY).build();
    }

    @Bean
    public Binding ticketCreatedBinding() {
        return BindingBuilder.bind(ticketCreatedQueue())
                .to(ticketCreatedExchange())
                .with(EMAIL_KEY_TICKET_CREATED);
    }

    @Bean
    public Binding ticketStatusBinding() {
        return BindingBuilder.bind(ticketStatusQueue())
                .to(ticketStatusExchange())
                .with(EMAIL_KEY_TICKET_STATUS);
    }

    @Bean
    public Binding ticketReplyBinding() {
        return BindingBuilder.bind(ticketReplyQueue())
                .to(ticketReplyExchange())
                .with(EMAIL_KEY_TICKET_REPLY);
    }
}
