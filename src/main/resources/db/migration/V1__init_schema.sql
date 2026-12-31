-- Enable pgvector extension for Spring AI embeddings
CREATE EXTENSION IF NOT EXISTS vector;

-- Roles & Users
CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       full_name VARCHAR(150) NOT NULL,
                       preferred_locale VARCHAR(10) NOT NULL DEFAULT 'en',
                       enabled BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                       updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE user_roles (
                            user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                            role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
                            PRIMARY KEY (user_id, role_id)
);

-- Seed default roles
INSERT INTO roles (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN')
    ON CONFLICT (name) DO NOTHING;

-- Courses & Lessons (trilingual-ready: en, am, de)
CREATE TABLE courses (
                         id BIGSERIAL PRIMARY KEY,
                         slug VARCHAR(120) NOT NULL UNIQUE,
                         title_en VARCHAR(200) NOT NULL,
                         title_am VARCHAR(200),
                         title_de VARCHAR(200),
                         description_en TEXT,
                         description_am TEXT,
                         description_de TEXT,
                         published BOOLEAN NOT NULL DEFAULT FALSE,
                         created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                         updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE lessons (
                         id BIGSERIAL PRIMARY KEY,
                         course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
                         sort_order INT NOT NULL,
                         title_en VARCHAR(200) NOT NULL,
                         title_am VARCHAR(200),
                         title_de VARCHAR(200),
                         content_en TEXT,
                         content_am TEXT,
                         content_de TEXT,
                         created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                         updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                         UNIQUE (course_id, sort_order)
);

-- Enrollments & Progress
CREATE TABLE enrollments (
                             id BIGSERIAL PRIMARY KEY,
                             user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                             course_id BIGINT NOT NULL REFERENCES courses(id) ON DELETE CASCADE,
                             enrolled_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                             UNIQUE (user_id, course_id)
);

CREATE TABLE lesson_progress (
                                 id BIGSERIAL PRIMARY KEY,
                                 user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
                                 lesson_id BIGINT NOT NULL REFERENCES lessons(id) ON DELETE CASCADE,
                                 completed BOOLEAN NOT NULL DEFAULT FALSE,
                                 completed_at TIMESTAMPTZ,
                                 UNIQUE (user_id, lesson_id)
);

-- Digital Materials (PDFs, audio tracks, vocabulary sheets)
CREATE TABLE materials (
                           id BIGSERIAL PRIMARY KEY,
                           course_id BIGINT REFERENCES courses(id) ON DELETE SET NULL,
                           lesson_id BIGINT REFERENCES lessons(id) ON DELETE SET NULL,
                           title_en VARCHAR(200) NOT NULL,
                           title_am VARCHAR(200),
                           title_de VARCHAR(200),
                           file_name VARCHAR(255) NOT NULL,
                           content_type VARCHAR(100) NOT NULL,
                           storage_path VARCHAR(500) NOT NULL,
                           uploaded_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);