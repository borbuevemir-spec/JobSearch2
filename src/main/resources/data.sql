create table if not exists users (
    id bigint auto_increment primary key,
    name varchar(50),
    surname varchar(50),
    age int,
    email varchar(50) unique,
    password varchar(50),
    phone_number varchar(50) unique,
    avatar varchar(100),
    account_type varchar(50)
);

insert into users (name, surname, age, email, password, phone_number, avatar, account_type)
values ('Alex', 'Doe', 21, 'alex@gmail.com', 'qwerty',
        '+996555111222', '', 'APPLICANT'),
        ('Mary', 'Doe', 25, 'mary@gmail.com', '123456',
         '+996555333444', '', 'EMPLOYER');

create table if not exists categories (
    id bigint auto_increment primary key,
    parent_id bigint,
    name varchar(255)
);

insert into categories (name, parent_id)
values ('IT and development', null);

insert into categories (name, parent_id)
values ('Java development',
        (select id from categories where name = 'IT and development' and parent_id is null)),
        ('Project management',
        (select id from categories where name = 'IT and development' and parent_id is null));

create table if not exists resumes (
    id bigint auto_increment primary key,
    category_id bigint,
    applicant_id bigint,
    title varchar(255),
    description text,
    city varchar(100),
    salary_from int,
    salary_to int,
    is_active boolean default true,
    experience varchar(100),
    created_date timestamp,
    updated_time timestamp,
    foreign key (category_id) references categories(id),
    foreign key (applicant_id) references users(id)
);

insert into resumes (category_id, applicant_id, title, description, city, salary_from, salary_to,
                     is_active, experience, created_date, updated_time)
values ((select id from categories where name = 'Java development'),
        (select id from users where email = 'alex@gmail.com'),
        'Junior Java developer', 'Looking for a Junior Java developer position',
        'Bishkek', 60000, 80000, true, '1 year',
        current_timestamp, current_timestamp),
        ((select id from categories where name = 'Project management'),
         (select id from users where email =  'alex@gmail.com'),
         'Middle Project manager', 'Looking for a Middle Project manager position',
         'Bishkek', 40000, 60000, true, '3 years',
         current_timestamp, current_timestamp);

create table if not exists vacancies (
    id bigint auto_increment primary key,
    category_id bigint,
    author_id bigint,
    name varchar(255),
    description text,
    city varchar(100),
    salary_from int,
    salary_to int,
    exp_from int,
    exp_to int,
    is_active boolean default true,
    created_time timestamp,
    updated_time timestamp,
    foreign key (category_id) references categories(id),
    foreign key (author_id) references users(id)
);

insert into vacancies (category_id, author_id, name, description, city, salary_from, salary_to,
                       exp_from, exp_to, is_active, created_time, updated_time)
values ((select id from categories where name = 'Java development'),
        (select id from users where email = 'mary@gmail.com'),
        'Java developer position', 'We are looking for a Junior Java developer', 'Bishkek',
        50000, 70000, 1, 3, true,
        current_timestamp, current_timestamp),
        ((select id from categories where name = 'Project management'),
         (select id from users where email = 'mary@gmail.com'),
         'Project manager position', 'We are looking for a Middle Project manager', 'Bishkek',
         70000, 90000, 3, 5, true,
         current_timestamp, current_timestamp);

create table if not exists responded_applicants (
    id bigint auto_increment primary key,
    resume_id bigint,
    vacancy_id bigint,
    confirmation boolean default true,
    foreign key (resume_id) references resumes(id),
    foreign key (vacancy_id) references vacancies(id)
);

insert into responded_applicants (confirmation, resume_id, vacancy_id)
values (true,
        (select id from resumes where title = 'Junior Java developer'
                                  and applicant_id = (select id from users where email = 'alex@gmail.com')),
        (select id from vacancies where name = 'Java developer position'));

create table if not exists contact_types (
    id bigint auto_increment primary key,
    name varchar(100)
);

insert into contact_types (name)
values ('Phone'), ('Telegram'), ('Email');

create table if not exists contact_infos (
    id bigint auto_increment primary key,
    type_id bigint,
    resume_id bigint,
    contact_value varchar(255),
    foreign key (type_id) references contact_types(id),
    foreign key (resume_id) references resumes(id)
);

insert into contact_infos (contact_value, type_id, resume_id)
values ('@alex_dev',
        (select id from contact_types where name = 'Telegram'),
        (select id from resumes where title = 'Junior Java developer'
                                and applicant_id = (select id from users where email = 'alex@gmail.com'))),
    ('+996555123123',
     (select id from contact_types where name = 'Phone'),
     (select id from resumes where title = 'Junior Java developer'
                             and applicant_id = (select id from users where email = 'alex@gmail.com')));

create table if not exists education_infos (
    id bigint auto_increment primary key,
    resume_id bigint,
    institution varchar(255),
    program varchar(255),
    degree varchar(100),
    start_date timestamp,
    end_date timestamp,
    foreign key (resume_id) references resumes(id)
);

insert into education_infos (institution, program, degree, start_date, end_date, resume_id)
values ('Kyrgyz State Technical University', 'Computer science', 'Bachelor',
        '2020-09-01', '2025-06-30',
        (select id from resumes where title = 'Junior Java developer'
                                and applicant_id = (select id from users where email = 'alex@gmail.com')));

create table if not exists work_experience_infos (
    id bigint auto_increment primary key,
    resume_id bigint,
    years int,
    company_name varchar(255),
    position varchar(255),
    responsibilities text,
    foreign key (resume_id) references resumes(id)
);

insert into work_experience_infos (years, company_name, position, responsibilities, resume_id)
values (2, 'IT-World', 'Intern Java developer',
        'Developing server-side applications using Spring Boot, writing SQL scripts',
        (select id from resumes where title = 'Junior Java developer'
                                and applicant_id = (select id from users where email = 'alex@gmail.com')));

create table if not exists messages (
    id bigint auto_increment primary key,
    responded_applicant_id bigint,
    content text,
    sent_at timestamp,
    foreign key (responded_applicant_id) references responded_applicants(id)
);

insert into messages (content, sent_at, responded_applicant_id)
values ('Hello! I am very interested in your vacancy. Will be glad to receive a feedback!',
        current_timestamp,
        (select id from responded_applicants
                   where resume_id = (select id from resumes where title = 'Junior Java developer'
                                        and applicant_id =
                                            (select id from users where email = 'alex@gmail.com'))
                    and vacancy_id = (select id from vacancies where name = 'Java developer position')));