package ru.vikhrenko.infrastructure.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.event.OrderSentForApprovalDto;
import ru.vikhrenko.infrastructure.postgres.jpa.OutboxMessageJpa;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.OutboxJpaRepository;

import java.util.UUID;

@Component
public class EventPublisherImpl implements EventPublisher {
    private final OutboxJpaRepository outboxJpaRepository;

    public EventPublisherImpl(OutboxJpaRepository outboxJpaRepository) {
        this.outboxJpaRepository = outboxJpaRepository;
    }

    @Override
    public void publish(OrderSentForApprovalDto event) {
        OutboxMessageJpa outboxMessageJpa = new OutboxMessageJpa();
        outboxMessageJpa.setTraceId(UUID.randomUUID().toString());
        try {
            outboxMessageJpa.setPayload(new ObjectMapper().writeValueAsString(event));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        outboxMessageJpa.setMessageId(UUID.randomUUID().toString());
        outboxJpaRepository.save(outboxMessageJpa);
    }
}
