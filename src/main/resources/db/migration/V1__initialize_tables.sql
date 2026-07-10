DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;
DROP TABLE IF EXISTS address;
DROP TABLE IF EXISTS account;
DROP TABLE IF EXISTS purchase_order;
DROP TABLE IF EXISTS order_detail;

CREATE TABLE author
(
    author_id   integer primary key auto_increment,
    author_name varchar(255) not null
);

CREATE TABLE book
(
    id        integer primary key auto_increment,
    title     varchar(255) not null,
    author_id integer      not null,
    price     integer      not null,
    quantity  integer      not null,
    foreign key (author_id) references author (author_id)
);

CREATE TABLE address
(
    address_id   integer primary key auto_increment,
    house_number varchar(4)  not null,
    street       varchar(20) not null,
    town         varchar(20) not null,
    county       varchar(50) not null,
    postcode     varchar(8)  not null
);

CREATE TABLE account
(
    account_id     integer primary key auto_increment,
    first_name     varchar(50),
    last_name      varchar(50),
    contact_number varchar(20),
    address_id     integer,
    email          varchar(50) not null,
    password       varchar(50),
    role           varchar(50),
    token          varchar(255),
    foreign key (address_id) references address (address_id)
);

CREATE TABLE purchase_order
(
    order_id           integer primary key auto_increment,
    account_id         integer not null,
    assigned_driver_id integer,
    status             varchar(50),
    foreign key (account_id) references account (account_id)
);

CREATE TABLE order_detail
(
    detail_id integer primary key auto_increment,
    order_id  integer,
    book_id   integer,
    foreign key (order_id) references purchase_order (order_id),
    foreign key (book_id) references book (id)
);

INSERT INTO author(author_name)
VALUES ('Jane Austen'),
       ('Paul Coelho'),
       ('Sidney Sheldon'),
       ('Ruskin Bond');

INSERT INTO book(title, author_id, price, quantity)
VALUES ('Pride And Prejudice', 1, 30, 10),
       ('The Alchemist', 2, 30, 10),
       ('Secret', 2, 30, 10),
       ('If Tomorrow Comes', 3, 30, 10),
       ('The Blue Umbrella', 4, 30, 10);

INSERT INTO address(house_number, street, town, county, postcode)
VALUES ('12', 'Boughey road', 'Stoke-On-Trent', 'Staffordshire', 'ST42BQ'),
       ('5', 'Leek Road', 'Stoke-On-Trent', 'Staffordshire', 'ST42BQ'),
       ('3', 'Ashford street', 'Stoke-On-Trent', 'Staffordshire', 'ST42BQ'),
       ('11', 'Boughey road', 'Stoke-On-Trent', 'Staffordshire', 'ST42BQ');

INSERT INTO account(first_name, last_name, contact_number, address_id, email, password, role)
VALUES ('Prasanna', 'Adusumalli', '+44 2123 123456', 1, 'pra1@gmail.com', 'pra1', 'admin'),
       ('Harry', 'Smith', '+44 2323 234567', 2, 'har1@gmail.com', 'har1', 'employee'),
       ('Mark', 'Smith', '+44 3434 123456', 3, 'mar1@gmail.com', 'mar1', 'customer'),
       ('George', 'Tinoco', '+44 4545 123456', 4, 'geo1@gmail.com', 'geo1', 'driver');

INSERT INTO purchase_order(account_id, status, assigned_driver_id)
VALUES (3, 'ORDERED', 4);

INSERT INTO order_detail(order_id, book_id)
VALUES (1, 1),
       (1, 3);