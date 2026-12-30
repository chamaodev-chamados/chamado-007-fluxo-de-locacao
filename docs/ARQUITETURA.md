# Arquitetura

Aplicação Spring Boot em camadas, pacote base `com.rotalivre.locacao`.

| Pacote | Responsabilidade |
|---|---|
| `controller` | Recebe as requisições e devolve DTOs |
| `service` | Regras de negócio, transações e cálculo de diárias (`RentalPricing`) |
| `repository` | Acesso ao banco com Spring Data JPA |
| `entity` | Entidades e enums do domínio |
| `dto` | Formatos de entrada e saída da API |
| `exception` | Exceções de negócio e o tratamento de erros |
| `config` | Configuração (o `Clock` com o fuso da loja) |

## Endpoints

| Método e rota | O que faz |
|---|---|
| `GET /vehicles`, `GET /vehicles/{id}` | Frota |
| `GET /customers/{id}` | Dados de um cliente |
| `POST /rentals` | Cria uma reserva |
| `GET /rentals/{id}` | Detalhe de uma locação |
| `GET /rentals?customerId=` | Locações de um cliente |

## Fluxo de uma requisição (reserva)

1. `RentalController` recebe `POST /rentals` e valida o corpo.
2. `RentalService.reserve`, dentro de uma transação, busca carro e cliente, confere as datas (com o `Clock`) e a disponibilidade, calcula o valor com `RentalPricing` e grava.
3. O controller converte a entidade em `RentalResponse`.
4. Se uma regra falhar, o `GlobalExceptionHandler` monta a resposta de erro.

## Modelo de dados

```
VEHICLE 1 ──── N RENTAL N ──── 1 CUSTOMER

VEHICLE:  id, plate, model, category, daily_rate
CUSTOMER: id, name, license_number, license_expires_on
RENTAL:   id, vehicle_id, customer_id, status, pickup_at, return_due_at, daily_rate, rental_amount
```

## Dados iniciais

A frota, os clientes e uma reserva de exemplo vêm de `src/main/resources/data.sql`, carregado a cada execução.

## Testes

Os testes de integração estendem `IntegrationTest`, que sobe a aplicação com `MockMvc` e um `MutableClock`, reiniciado em **2027-03-10 12:00** (horário de Brasília) antes de cada teste. Cada teste cria os próprios carros e clientes.
