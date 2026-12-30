# Chamado 007: Fluxo da locação (retirada, devolução e multa por atraso)

| | |
|---|---|
| **ID** | 007 |
| **Tipo** | Feature |
| **Nível** | Difícil |
| **Prioridade** | Alta |
| **Aberto por** | Rogério Antunes, gerente da loja |

## Contexto

Aqui é o Rogério, da RotaLivre. O sistema só faz a **reserva**. Retirada, devolução e cancelamento a gente anota numa planilha e calcula a multa na calculadora, cada atendente de um jeito. Mês passado cobramos multa de quem atrasou dez minutos e esquecemos de cobrar de quem atrasou dois dias. E já prometemos para o dia seguinte um carro que o cliente anterior ainda não tinha trazido. Quero o fluxo inteiro dentro do sistema.

## Descrição

Três ações novas sobre uma locação, todas sem corpo na requisição, respondendo **200** com a locação atualizada:

| Ação | Rota | De | Para |
|---|---|---|---|
| Retirada | `POST /rentals/{id}/pickup` | `RESERVED` | `PICKED_UP` |
| Devolução | `POST /rentals/{id}/return` | `PICKED_UP` | `RETURNED` |
| Cancelamento | `POST /rentals/{id}/cancel` | `RESERVED` | `CANCELLED` |

"Agora" é o momento da requisição, no horário de Brasília, com precisão de segundos (frações são descartadas).

## Critérios de aceite

- **CA-01 (transições):** só existem as transições da tabela. Qualquer outra (devolver sem retirar, cancelar depois de retirar, repetir uma ação) é recusada com **409**. Locação inexistente: **404**.
- **CA-02 (janela de retirada):** a retirada vale a partir de 1 hora antes de `pickupAt` (exatamente 1 hora antes é aceito) e até antes de `returnDueAt` (no instante de `returnDueAt` já é recusada). Fora disso, **409**. Retirar mais cedo ou mais tarde não muda o prazo nem o valor.
- **CA-03 (condições da retirada):** **409** se a CNH do cliente estiver vencida na data em que a retirada é feita, ou seja, hoje (não a data de `pickupAt`; CNH que vence hoje ainda vale), ou se o carro ainda estiver com outro cliente.
- **CA-04 (cancelamento):** é grátis até 24 horas antes de `pickupAt` (exatamente 24 horas antes ainda é grátis). Depois disso, inclusive quando o cliente não apareceu, custa **uma diária** da locação.
- **CA-05 (multa por atraso):** há 1 hora de tolerância: devolver até `returnDueAt` + 1 hora, inclusive, não gera multa. Passou disso, o atraso é contado **desde `returnDueAt`**, em períodos de 24 horas completos ou iniciados. `lateFee = dailyRate × 1,20 × períodos de atraso`, arredondado **uma única vez**, no resultado, para 2 casas (`HALF_UP`). Com diária de 99,99:

  | Atraso | Períodos | `lateFee` |
  |---|---|---|
  | 1h00min00s | 0 | 0,00 |
  | 1h00min01s | 1 | 119,99 |
  | 24h | 1 | 119,99 |
  | 48h00min01s | 3 | 359,96 |

- **CA-06 (devolução antecipada): a decidir.** Quando o carro volta antes de `returnDueAt`, a loja ainda não fechou o que cobrar. **A decisão é sua**, entre:
  - **A:** cobrar o valor contratado (`rentalAmount`); ou
  - **B:** cobrar as diárias de `pickupAt` até a devolução (mesma contagem da reserva, mínimo de uma, nunca acima do contratado).

  Registre a escolha e o motivo em `docs/adr/0002-devolucao-antecipada.md` e cubra-a com teste.
- **CA-07 (disponibilidade para novas reservas):**
  - locação cancelada não ocupa o carro;
  - carro devolvido fica livre na hora, mesmo que antes do prazo;
  - carro retirado continua ocupando o período contratado;
  - se o carro está **atrasado** (retirado e já passou da tolerância do CA-05), uma reserva com `pickupAt` a menos de 24 horas de agora é recusada (**409**). A exatamente 24 horas ou mais, vale a regra normal.
- **CA-08 (resposta):** toda resposta de locação passa a ter também:

  | Campo | Conteúdo |
  |---|---|
  | `pickedUpAt`, `returnedAt` | quando aconteceu; `null` antes disso |
  | `lateFee`, `cancellationFee` | `0.00` enquanto não houver cobrança |
  | `totalAmount` | o que o cliente paga. `RESERVED` e `PICKED_UP`: `rentalAmount`. `RETURNED`: diárias cobradas + `lateFee`. `CANCELLED`: `cancellationFee` |

  `rentalAmount` é o valor contratado e nunca muda.
- **CA-09 (recusas):** quando uma ação é recusada, nada muda. Os erros seguem [`CONVENCOES.md`](CONVENCOES.md).
- **CA-10:** a nova funcionalidade possui testes automatizados, cobrindo os caminhos aceitos, os recusados e os limites de horário.

## Fora de escopo

- Pagamento, quilometragem, combustível, avarias e alteração de reserva.
- **Limitação conhecida:** requisições simultâneas sobre o mesmo carro ou a mesma locação não precisam ser tratadas neste chamado.

## Restrições

- Não quebre os testes existentes, nem os apague ou enfraqueça.
- Use o `Clock` injetado para saber o momento atual.
- Não troque o banco de dados nem as versões das dependências.
- Prazo fictício: o Rogério quer o fluxo no ar antes das férias de julho.

<details>
<summary>Precisa de uma pista?</summary>

Antes de programar, monte uma grade com os estados nas linhas e as ações nas colunas e preencha cada casa. Depois releia o que o sistema **já faz** e pergunte, para cada regra atual, se ela continua valendo quando a locação pode estar em outros estados. Para os limites de horário, os testes têm um relógio que você pode adiantar (`MutableClock`).

</details>
