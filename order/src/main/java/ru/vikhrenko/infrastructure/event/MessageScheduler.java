package ru.vikhrenko.infrastructure.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.vikhrenko.core.ports.input.service.EventListenerService;
import ru.vikhrenko.event.OrderSentForApprovalDto;
import ru.vikhrenko.infrastructure.postgres.jpa.OutboxMessageJpa;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.OutboxJpaRepository;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class MessageScheduler {
    private final OutboxJpaRepository outboxJpaRepository;
    private final RabbitTemplate rabbitTemplate;

    @Scheduled(fixedDelay = 3000)
    @Transactional
    public void sendMessages() {
        List<OutboxMessageJpa> messageJpas = outboxJpaRepository.findBySentFalse();
        for (OutboxMessageJpa message: messageJpas) {
            try {
                OrderSentForApprovalDto dto = new ObjectMapper().readValue(message.getPayload(), OrderSentForApprovalDto.class);
                rabbitTemplate.convertAndSend(
                        "order.exchange",
                        "order.sent.for.approval",
                        dto,
                        m -> {
                            m.getMessageProperties().setMessageId(message.getMessageId());
                            return m;
                        }
                );
                log.info("Message sent");
                message.setSent(true);
                outboxJpaRepository.save(message);
            }
            catch (Exception e) {
                log.error("Failed to send message");
            }
        }
    }
}
