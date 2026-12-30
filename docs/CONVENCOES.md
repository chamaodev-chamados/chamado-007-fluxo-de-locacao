# Convenções

## Código

- Código e nomes de classes, métodos e variáveis em **inglês**. Documentação em português.
- Pacotes por camada (`controller`, `service`, `repository`, `entity`, `dto`, `exception`, `config`).
- DTOs terminam em `Request` ou `Response` e são `record`.
- Injeção de dependências pelo **construtor**, sem `@Autowired` em campos de classes de produção.
- Controllers não contêm regra de negócio.
- Entidades não têm setters.
- Dinheiro é sempre `BigDecimal` com 2 casas.
- O momento atual vem sempre do `Clock` injetado.

## Erros

| Situação | Como sinalizar | Resposta |
|---|---|---|
| Entrada inválida (campo ausente, formato errado) | Bean Validation no `Request` (`@Valid`) | **400** |
| Recurso inexistente | `ResourceNotFoundException` | **404** |
| Regra de negócio violada | `BusinessRuleException` | **409** |

O formato da resposta de erro é sempre:

```json
{ "status": 404, "message": "Veículo não encontrado." }
```

## Testes

- JUnit 5, AssertJ e MockMvc.
- Nome no formato `metodo_shouldComportamento`, por exemplo `reserve_shouldRejectOverlappingPeriod`.
- Cada teste cria os próprios dados e não depende da ordem de execução.

## Commits

Estilo Conventional Commits, em inglês: `feat: ...`, `test: ...`, `docs: ...`.
