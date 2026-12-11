# Social Network (OTUS Highload Architect)

Монолитное приложение на Spring Boot + PostgreSQL (без ORM, JdbcTemplate).

## Стек
- Java 17, Spring Boot
- PostgreSQL 16 (Docker)
- Liquibase (миграции)
- JWT (аутентификация)
- BCrypt (хеширование паролей)

## 🚀 Быстрый запуск (Docker)

Требуется только Docker и Docker Compose.

```bash
git clone <ваш-репо>
cd social_network
docker compose up --build