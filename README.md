# Hotel Pônei Saltitante

Sistema interno de gestão hoteleira desenvolvido em Java.

## Como executar

Com o Java instalado, navegue até a pasta do projeto e compile os dois arquivos:

```
javac Hotel.java CadastroHospedes.java
```

Em seguida execute:

```
java Hotel
```

A senha de acesso ao sistema é `2678`.

## Estrutura

O projeto é composto por dois arquivos:

**Hotel.java** — arquivo principal. Contém a autenticação, o menu e todos os subprogramas:
- `identidade` — login com até 3 tentativas
- `reserva_quartos` — reserva de quartos com tipos e mapa de ocupação
- `eventos` — seleção de auditório, agenda, garçons e buffet
- `ar_condicionado` — comparativo de orçamentos entre empresas
- `abastecimento` — análise de combustível entre os postos Wayne Oil e Stark Petrol
- `relatorios` — consolidação de dados da sessão

**CadastroHospedes.java** — subprograma de cadastro. Gerencia a lista de hóspedes com até 15 entradas, permitindo cadastrar, pesquisar, listar, atualizar e remover.