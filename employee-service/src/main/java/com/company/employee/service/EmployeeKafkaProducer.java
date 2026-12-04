package com.company.employee.service;

import com.company.employee.dto.EmployeeEventDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmployeeKafkaProducer {

    private final KafkaTemplate<String, EmployeeEventDto> kafkaTemplate;

    public EmployeeKafkaProducer(
            KafkaTemplate<String, EmployeeEventDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmployeeEvent(EmployeeEventDto employee) {

        kafkaTemplate.send(
                "employee-created",
                employee.getId().toString(),
                employee);

        System.out.println("Kafka event sent: " + employee.getName());
    }
}