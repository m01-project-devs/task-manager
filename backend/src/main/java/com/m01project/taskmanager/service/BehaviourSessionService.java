package com.m01project.taskmanager.service;

import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class BehaviourSessionService {

    private final JdbcTemplate jdbcTemplate;

    public BehaviourSessionService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public UUID startSession(long userId) {
        UUID sessionId = UUID.randomUUID();

        jdbcTemplate.update(
                "INSERT INTO behavior_sessions (id, user_id) VALUES (?, ?)",
                sessionId,
                userId
        );

        return sessionId;
    }

    public void recordEvent(UUID sessionId, String eventType) {
        jdbcTemplate.update(
                "INSERT INTO behavior_events (session_id, event_type) VALUES (?, ?)",
                sessionId,
                eventType
        );
    }
}
