# Sobre a RotaLivre

A RotaLivre é uma locadora de carros de uma loja só, em Campinas. Tem uma frota pequena (hatches, sedãs e SUVs) e atende no balcão.

## O que o sistema faz

- Mostra a frota e o valor da diária de cada carro.
- Guarda os clientes e a validade da CNH.
- Registra reservas, sem deixar o mesmo carro ser reservado duas vezes no mesmo período.

Retirada, devolução, cancelamento e multas ainda são controlados numa planilha.

## Vocabulário

| Termo | No código | Significado |
|---|---|---|
| Veículo | `Vehicle` | Carro da frota, com placa, categoria e diária |
| Cliente | `Customer` | Quem aluga; precisa de CNH válida para retirar |
| Locação | `Rental` | O contrato, desde a reserva |
| Retirada | `pickupAt` | Data e hora combinadas para o cliente pegar o carro |
| Devolução prevista | `returnDueAt` | Prazo para o cliente trazer o carro |
| Diária | `dailyRate` | Preço por período de 24 horas, completo ou iniciado |
| Valor contratado | `rentalAmount` | Diária × número de diárias da reserva |
