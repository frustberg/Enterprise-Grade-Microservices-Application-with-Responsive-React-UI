package com.frustberg.notification.listener;
import org.springframework.amqp.rabbit.annotation.RabbitListener; import org.springframework.stereotype.Component;
@Component public class OrderListener { @RabbitListener(queues = "orders.created.queue") public void handle(Long orderId){ System.out.println("[notification] order created: " + orderId); } }
