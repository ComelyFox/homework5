package org.example.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.example.email.EmailService;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserEventConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "notification-group")
    public void consume(UserEvent event) {
        log.info("Получено событие: {} для {}", event.eventType(), event.email());
        switch (event.eventType()) {
            case "USER_CREATED" -> emailService.sendAccountCreatedEmail(event.email());
            case "USER_DELETED" -> emailService.sendAccountDeletedEmail(event.email());
            default -> log.warn("Неизвестный тип события: {}", event.eventType());
        }
    }
}
