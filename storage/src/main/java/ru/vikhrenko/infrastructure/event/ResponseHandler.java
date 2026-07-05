package ru.vikhrenko.infrastructure.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.vikhrenko.core.ports.input.service.EventHandler;
import ru.vikhrenko.event.OrderSentForApprovalDto;
import ru.vikhrenko.infrastructure.postgres.jpa.InboxJpa;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.InboxJpaRepository;

import java.util.Optional;

@Component
@AllArgsConstructor
@Slf4j
public class ResponseHandler {
    private final EventHandler service;
    private final InboxJpaRepository inboxRepository;

    @RabbitListener(queues = "order.sent.queue")
    @Transactional
    public void handle(Message message) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String id = message.getMessageProperties().getMessageId();
            Optional<InboxJpa> inboxJpaOpt = inboxRepository.findById(id);
            if (inboxJpaOpt.isPresent() && inboxJpaOpt.get().isProcessed())
                return;
            OrderSentForApprovalDto event = objectMapper.readValue(message.getBody(), OrderSentForApprovalDto.class);
            service.handle(event);
            InboxJpa inboxJpa = new InboxJpa();
            inboxJpa.setMessageId(message.getMessageProperties().getMessageId());
            inboxJpa.setProcessed(true);
            inboxRepository.save(inboxJpa);
            log.info("order sent for approval message handle");
        }
        catch (Exception e) {
            log.error("Failed to handle message");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}