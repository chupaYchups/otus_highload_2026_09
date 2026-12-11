# Social Network (OTUS Highload Architect)

Монолитное приложение — заготовка социальной сети. Реализованы регистрация, авторизация и получение анкеты пользователя по ID.

## Стек
- Java 17, Spring Boot
- PostgreSQL 16 (Docker)
- Liquibase — миграции схемы БД
- JdbcTemplate — доступ к БД без ORM
- JWT — аутентификация по токену
- BCrypt — хеширование паролей

## 🚀 Постман коллекция 
в корне проекта, в папке postman

## 🚀 Быстрый запуск (Docker)

Требуется только Docker и Docker Compose.

```bash
git clone https://github.com/chupaYchups/otus_highload_2026_09.git
cd otus_highload_2026_09
docker compose up --build