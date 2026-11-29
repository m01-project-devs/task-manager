CREATE TABLE behavior_sessions (
                                   id UUID PRIMARY KEY,
                                   user_id BIGINT NOT NULL REFERENCES users(id),
                                   started_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE behavior_events (
                                 id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 session_id UUID NOT NULL REFERENCES behavior_sessions(id),
                                 event_type VARCHAR(50) NOT NULL,
                                 occurred_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_behavior_events_session_time
    ON behavior_events (session_id, occurred_at);