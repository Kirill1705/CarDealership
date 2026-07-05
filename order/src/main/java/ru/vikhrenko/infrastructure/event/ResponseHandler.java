package ru.vikhrenko.infrastructure.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.vikhrenko.core.ports.input.service.EventListenerService;
import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;

@Component
@AllArgsConstructor
@Slf4j
public class ResponseHandler {
    private final EventListenerService service;

    @RabbitListener(queues = "order.response.queue")
    @Transactional
    public void handle(Message message, @Header(AmqpHeaders.RECEIVED_ROUTING_KEY) String routingKey) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            if (routingKey.equals("order.approved")) {
                OrderApproved approved = objectMapper.readValue(message.getBody(), OrderApproved.class);
                service.approvedEvent(approved);
                log.info("approved order message handle");
                return;
            }
            if (routingKey.equals("order.rejected")) {
                OrderRejected rejected = objectMapper.readValue(message.getBody(), OrderRejected.class);
                service.rejectEvent(rejected);
                log.info("rejected order message handle");
                return;
            }
            throw new RuntimeException("unknown routing key");
        }
        catch (Exception e) {
            log.error("Failed to handle message");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
