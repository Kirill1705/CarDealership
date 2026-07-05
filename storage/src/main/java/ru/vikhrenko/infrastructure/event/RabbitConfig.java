package ru.vikhrenko.infrastructure.event;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String STORAGE_EXCHANGE = "storage.exchange";
    public static final String ORDER_SENT_QUEUE = "order.sent.queue";
    public static final String ORDER_RESPONSE_QUEUE = "order.response.queue";

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Queue orderSentQueue() {
        return new Queue(ORDER_SENT_QUEUE, true);
    }

    @Bean
    public Binding orderSentBinding() {
        return BindingBuilder.bind(orderSentQueue())
                .to(orderExchange())
                .with("order.sent.for.approval");
    }

    @Bean
    public TopicExchange storageExchange() {
        return new TopicExchange(STORAGE_EXCHANGE);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}