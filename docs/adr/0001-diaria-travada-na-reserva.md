# ADR 0001: a diária é travada na reserva

**Contexto:** o preço das diárias muda conforme a temporada, e o cliente reclama quando paga um valor diferente do combinado.

**Decisão:** a locação guarda uma cópia da diária do carro (`dailyRate`) e o valor contratado (`rentalAmount`) no momento da reserva.

**Consequência:** mudar o preço de um carro não altera reservas já feitas. Qualquer cobrança ligada a uma locação usa a diária gravada nela.
