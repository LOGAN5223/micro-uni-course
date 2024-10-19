create table if not exists COURSES
(
    ID bigint auto_increment,
    constraint COURSES_pk
        primary key (ID),
    UUID            CHARACTER VARYING,
    SEQUENCE_NUMBER INTEGER,
    PERIOD_FROM     DATE,
    PERIOD_TO       DATE,
    PRESENT_TIME    BOOLEAN,
    SCHOOL          CHARACTER VARYING,
    COURSE_NAME     CHARACTER VARYING,
    DESCRIPTION     CHARACTER VARYING,
    CERTIFICATE_URL CHARACTER VARYING
);

create table if not exists PROCESSED_EVENTS
(
    ID         bigint auto_increment,
    MESSAGE_ID text not null,
    EVENT_KEY  text not null,
    constraint processed_events_pk
        primary key (ID)
);

create table if not exists USER_MODELS
(
    ID bigint auto_increment,
    constraint USER_MODELS_pk
        primary key (ID),
    UUID            CHARACTER VARYING,
    EMAIL     CHARACTER VARYING,
    PASSWORD CHARACTER VARYING
);
create table if not exists MAIN_EDUCATION(
    ID bigint auto_increment,
    constraint MAIN_EDUCATION_pk
        primary key (ID),
    UUID            CHARACTER VARYING,
    SEQUENCE_NUMBER INTEGER,
    PERIOD_FROM     DATE,
    PERIOD_TO       DATE,
    PRESENT_TIME    BOOLEAN,
    INSTITUTION     CHARACTER VARYING,
    FACULTY         CHARACTER VARYING,
    SPECIALITY      CHARACTER VARYING
);

INSERT INTO PUBLIC.COURSES (
                            UUID,
                            SEQUENCE_NUMBER,
                            PERIOD_FROM,
                            PERIOD_TO,
                            PRESENT_TIME,
                            SCHOOL,
                            COURSE_NAME,
                            DESCRIPTION,
                            CERTIFICATE_URL
)
VALUES (
        'uuid-1',
        123,
        '2024-09-03',
        '2024-09-26',
        true,
        'School-1',
        'Java-1',
        'deleted',
        'no-url'
);
INSERT INTO PUBLIC.COURSES (
    UUID,
    SEQUENCE_NUMBER,
    PERIOD_FROM,
    PERIOD_TO,
    PRESENT_TIME,
    SCHOOL,
    COURSE_NAME,
    DESCRIPTION,
    CERTIFICATE_URL
)
VALUES (
           'uuid-2',
           1234,
           '2024-09-03',
           '2024-09-26',
           true,
           'School-2',
           'Java-2',
           'deleted',
           'no-url'
);
INSERT INTO PUBLIC.COURSES (
    UUID,
    SEQUENCE_NUMBER,
    PERIOD_FROM,
    PERIOD_TO,
    PRESENT_TIME,
    SCHOOL,
    COURSE_NAME,
    DESCRIPTION,
    CERTIFICATE_URL
)
VALUES (
           'uuid-3',
           123,
           '2024-09-03',
           '2024-09-26',
           false,
           'School-3',
           'Java-3',
           'deleted',
           'no-url'
);
INSERT INTO PUBLIC.MAIN_EDUCATION(
                                  UUID,
                                  SEQUENCE_NUMBER,
                                  PERIOD_FROM,
                                  PERIOD_TO,
                                  PRESENT_TIME,
                                  INSTITUTION,
                                  FACULTY,
                                  SPECIALITY
)
VALUES (
           'uuid-1',
           123,
           '2024-09-03',
           '2024-09-26',
           false,
           'Inst-1',
           'Kotlin-1',
           'Kotlin-man-1'
);
INSERT INTO PUBLIC.MAIN_EDUCATION(
    UUID,
    SEQUENCE_NUMBER,
    PERIOD_FROM,
    PERIOD_TO,
    PRESENT_TIME,
    INSTITUTION,
    FACULTY,
    SPECIALITY
)
VALUES (
           'uuid-2',
           123,
           '2024-09-03',
           '2024-09-26',
           false,
           'Inst-2',
           'Kotlin-2',
           'Kotlin-man-2'
);
INSERT INTO PUBLIC.MAIN_EDUCATION(
    UUID,
    SEQUENCE_NUMBER,
    PERIOD_FROM,
    PERIOD_TO,
    PRESENT_TIME,
    INSTITUTION,
    FACULTY,
    SPECIALITY
)
VALUES (
           'uuid-3',
           123,
           '2024-09-03',
           '2024-09-26',
           true,
           'Inst-3',
           'Kotlin-3',
           'Kotlin-man-3'
);

INSERT INTO PUBLIC.USER_MODELS(
    UUID,
    EMAIL,
    PASSWORD
)
VALUES (
           'uuid-3',
           'mail@mail.ru',
           '$2a$10$ullE622vsnjaC7KcBrp9teEylSU3XDyfUitVT8RWRWV29Ob4w8wYS'
);
