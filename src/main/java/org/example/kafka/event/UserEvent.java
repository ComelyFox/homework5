package org.example.kafka.event;

import org.example.enums.EventType;

public record UserEvent(
        EventType eventType,
        String email
) {
}
