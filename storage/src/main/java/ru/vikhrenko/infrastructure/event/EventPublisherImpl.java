package ru.vikhrenko.infrastructure.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;
import ru.vikhrenko.infrastructure.postgres.jpa.OutboxMessageJpa;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.OutboxJpaRepository;

import java.util.UUID;

@Component
public class EventPublisherImpl implements EventPublisher {
    private final OutboxJpaRepository outboxJpaRepository;

    public EventPublisherImpl(OutboxJpaRepository outboxJpaRepository) {
        this.outboxJpaRepository = outboxJpaRepository;
    }

    public void publish(String body, String routingKey) {
        OutboxMessageJpa outboxMessageJpa = new OutboxMessageJpa();
        outboxMessageJpa.setTraceId(UUID.randomUUID().toString());
        outboxMessageJpa.setBody(body);
        outboxMessageJpa.setRoutingKey(routingKey);
        outboxMessageJpa.setMessageId(UUID.randomUUID().toString());
        outboxJpaRepository.save(outboxMessageJpa);
    }

    @Override
    public void publishApproved(OrderApproved event) {
        try {
            publish(new ObjectMapper().writeValueAsString(event), "order.approved");
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void publishRejected(OrderRejected event) {
        try {
            publish(new ObjectMapper().writeValueAsString(event), "order.rejected");
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
