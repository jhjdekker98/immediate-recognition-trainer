CREATE TABLE classes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    role ENUM ('student', 'teacher', 'admin') NOT NULL DEFAULT 'student',
    class_id BIGINT,
    CONSTRAINT fk_users_class
        FOREIGN KEY (class_id)
        REFERENCES classes(id)
        ON DELETE SET NULL
);

CREATE TABLE oauth_accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    provider VARCHAR(50) NOT NULL,
    provider_user_id VARCHAR(255) NOT NULL,
    access_token TEXT,
    refresh_token TEXT,
    token_expiry TIMESTAMP,
    CONSTRAINT fk_oauth_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT uq_provider_user UNIQUE (provider, provider_user_id)
);

CREATE TABLE prompt_sets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE prompts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    set_id BIGINT NOT NULL,
    source VARCHAR(2048) NOT NULL,
    target VARCHAR(2048) NOT NULL,
    CONSTRAINT fk_prompts_set
        FOREIGN KEY (set_id)
        REFERENCES prompt_sets(id)
        ON DELETE CASCADE
);

CREATE TABLE class_sets (
    class_id BIGINT NOT NULL,
    set_id BIGINT NOT NULL,
    PRIMARY KEY (class_id, set_id),
    CONSTRAINT fk_classsets_class
        FOREIGN KEY (class_id)
        REFERENCES classes(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_classsets_set
        FOREIGN KEY (set_id)
        REFERENCES prompt_sets(id)
        ON DELETE CASCADE
);

CREATE TABLE attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    prompt_id BIGINT NOT NULL,
    correct BOOLEAN NOT NULL,
    attempted_at TIMESTAMP DEFAULT NOW() NOT NULL,
    CONSTRAINT fk_attempts_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT fk_attempts_prompt
        FOREIGN KEY (prompt_id)
        REFERENCES prompts(id)
        ON DELETE CASCADE
);
