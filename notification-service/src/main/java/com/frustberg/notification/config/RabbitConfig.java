package com.frustberg.notification.config;
import org.springframework.amqp.core.*; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class RabbitConfig { @Bean public TopicExchange ordersExchange(){ return new TopicExchange("orders.exchange"); } @Bean public Queue ordersQueue(){ return new Queue("orders.created.queue"); } @Bean public Binding binding(){ return BindingBuilder.bind(ordersQueue()).to(ordersExchange()).with("orders.created"); } }
