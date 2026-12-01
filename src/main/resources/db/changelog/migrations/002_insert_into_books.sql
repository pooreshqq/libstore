--liquibase formatted sql
--changeset Aktan Dzhumabekov:2

insert into BOOKS(title, author, publisher, publishingYear, price, quantity)
values("Побег из Шоушенка", "Стивен Кинг", "Эксмо", "2006", 1500, 20),
      ("Зеленая миля", "Стивен Кинг", "Эксмо", 2012, 2000, 14),
      ("Оно", "Стивен Кинг", "АСТ", 2024, 2300, 10);