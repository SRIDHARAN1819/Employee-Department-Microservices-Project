package com.company.employee.service;

import com.company.employee.dto.EmployeeEventDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMessageProducer {

    private final RabbitTemplate rabbitTemplate;

    public EmployeeMessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendEmployeeCreatedMessage(EmployeeEventDto employee) {

        rabbitTemplate.convertAndSend(
                "employee.exchange",
                "employee.routingkey",
                employee);

        System.out.println("Employee event sent: " + employee.getName());
    }
}