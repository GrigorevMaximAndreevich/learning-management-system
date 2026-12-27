CREATE TABLE teachers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL
);

CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    teacher_id BIGSERIAL NOT NULL,
    CONSTRAINT fk_courses_teacher
        FOREIGN KEY (teacher_id)
            REFERENCES teachers(id) ON DELETE CASCADE
);

CREATE TABLE groups (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL
);

CREATE TABLE students_groups (
    student_id BIGSERIAL NOT NULL,
    group_id BIGSERIAL NOT NULL,
    PRIMARY KEY (student_id, group_id),
    CONSTRAINT fk_students
        FOREIGN KEY (student_id)
            REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT fk_groups
        FOREIGN KEY (group_id)
            REFERENCES groups(id) ON DELETE CASCADE
);

CREATE TABLE schedules (
    id BIGSERIAL PRIMARY KEY,
    group_id BIGINT NOT NULL,
    teacher_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    CONSTRAINT fk_schedules_group
        FOREIGN KEY (group_id)
            REFERENCES groups(id) ON DELETE CASCADE,
    CONSTRAINT fk_schedules_teacher
        FOREIGN KEY (teacher_id)
            REFERENCES teachers(id) ON DELETE CASCADE,
    CONSTRAINT fk_schedules_course
        FOREIGN KEY (course_id)
            REFERENCES courses(id) ON DELETE CASCADE,
    CONSTRAINT chk_dates CHECK (end_date > start_date)
);