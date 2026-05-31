package org.itap.employeemanagement.kafka.producer;

import org.itap.employeemanagement.kafka.event.EmployeeEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmployeeEventProducer {

    private static final String TOPIC = "employee-events";

    private final KafkaTemplate<String, EmployeeEvent> kafkaTemplate;

    public EmployeeEventProducer(KafkaTemplate<String, EmployeeEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmployeeEvent(EmployeeEvent employeeEvent) {
        kafkaTemplate.send(TOPIC, employeeEvent);

        System.out.println("Employee Event Sent To Kafka: " + employeeEvent.getEventType());
    }
}