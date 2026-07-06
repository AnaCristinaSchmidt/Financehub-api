# FinanceHub API - Endpoints

Base URL local: `http://localhost:8080/api`

Swagger: `http://localhost:8080/api/swagger-ui.html`

## Autenticacao

- `POST /auth/register`
- `POST /auth/login`
- `POST /auth/refresh`

## Recursos protegidos

Enviar `Authorization: Bearer <accessToken>`.

- `GET /users/me`
- `PUT /users/me`
- `PATCH /users/me/password`
- `DELETE /users/me`
- `GET|POST /accounts`
- `PUT|DELETE /accounts/{id}`
- `GET|POST /cards`
- `PUT|DELETE /cards/{id}`
- `GET|POST /categories`
- `PUT|DELETE /categories/{id}`
- `GET|POST /transactions`
- `GET|PUT|DELETE /transactions/{id}`
- `GET|POST /goals`
- `PUT|DELETE /goals/{id}`
- `GET|POST /budgets`
- `PUT /budgets/{id}`
- `GET /dashboard?month=2026-07`
- `GET /reports/transactions.csv`
- `GET /reports/transactions.pdf`
