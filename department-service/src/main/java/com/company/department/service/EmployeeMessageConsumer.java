package com.company.department.service;

import com.company.department.dto.EmployeeEventDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMessageConsumer {

    @RabbitListener(queues = "employee.queue")
    public void receiveEmployeeMessage(EmployeeEventDto employee) {

        System.out.println("Employee received from RabbitMQ:");
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("Department ID: " + employee.getDepartmentId());
    }
}