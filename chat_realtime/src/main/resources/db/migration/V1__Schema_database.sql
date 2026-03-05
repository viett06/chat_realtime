-- =============================
-- TABLE: users
-- =============================
CREATE TABLE users (
    id              VARCHAR(255) PRIMARY KEY,
    first_name      VARCHAR(255),
    last_name       VARCHAR(255),
    email           VARCHAR(255) UNIQUE,
    last_seen       TIMESTAMP,

    created_date    TIMESTAMP,
    last_modified_date TIMESTAMP
);

-- =============================
-- TABLE: chat
-- =============================
CREATE TABLE chat (
    id              VARCHAR(255) PRIMARY KEY,
    sender_id       VARCHAR(255),
    recipient_id    VARCHAR(255),

    created_date    TIMESTAMP,
    last_modified_date TIMESTAMP,

    CONSTRAINT fk_chat_sender
        FOREIGN KEY (sender_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_chat_recipient
        FOREIGN KEY (recipient_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- =============================
-- SEQUENCE: message sequence
-- =============================
CREATE SEQUENCE msg_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

-- =============================
-- TABLE: message
-- =============================
CREATE TABLE message (
    id              BIGINT PRIMARY KEY DEFAULT nextval('msg_seq'),
    content         TEXT,
    state_message   VARCHAR(50),
    type            VARCHAR(50),
    sender_id       VARCHAR(255) NOT NULL,
    receiver_id     VARCHAR(255) NOT NULL,
    chat_id         VARCHAR(255),
    media_file_path VARCHAR(500),

    created_date    TIMESTAMP,
    last_modified_date TIMESTAMP,

    CONSTRAINT fk_message_chat
        FOREIGN KEY (chat_id)
        REFERENCES chat(id)
        ON DELETE CASCADE
);

-- =============================
-- INDEXES (performance optimization)
-- =============================

CREATE INDEX idx_chat_sender ON chat(sender_id);
CREATE INDEX idx_chat_recipient ON chat(recipient_id);
CREATE INDEX idx_message_chat ON message(chat_id);
CREATE INDEX idx_message_sender ON message(sender_id);
CREATE INDEX idx_message_receiver ON message(receiver_id);