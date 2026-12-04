package com.company.department.service;

import com.company.department.dto.EmployeeEventDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmployeeKafkaConsumer {

    @KafkaListener(topics = "employee-created", groupId = "department-group")
    public void receiveEmployeeEvent(EmployeeEventDto employee) {

        System.out.println("Kafka Employee Event Received:");
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("Department ID: " + employee.getDepartmentId());
    }
}