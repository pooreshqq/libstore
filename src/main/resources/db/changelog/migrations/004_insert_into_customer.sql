--liquibase formatted sql
--changeset Aktan Dzhumabekov:2

insert into CUSTOMERS(fullName, phoneNumber, email)
values("Актан Джумабеков", "+996555000111", "admin@test.com"),
      ("Багарт Нурмуканбетов", "+996555000112", "test1@test.com"),
      ("Ильяс Джапаров", "+996555000113", "test2@test.com");
