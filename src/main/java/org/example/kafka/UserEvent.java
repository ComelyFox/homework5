package org.example.kafka;

public record UserEvent(String eventType, String email) {}