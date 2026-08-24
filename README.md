# Sistema de Controle de Reservas de Hotel

Projeto desenvolvido em Java (sem frameworks/bibliotecas externas) como exercício de
fixação de **orientação a objetos**, **vetores**, **laços de repetição**, **condicionais**
e **boas práticas de código**.

## Funcionalidades

O programa roda em console e oferece um menu principal com as seguintes opções:

1. **Nova reserva** — cadastra um hóspede (nome, tipo de quarto, dias de estadia e
   valor da diária), com validação dos dados.
2. **Listar reservas** — exibe todas as reservas cadastradas, com o valor total
   calculado (dias × diária).
3. **Buscar reserva por nome do hóspede** — busca por parte do nome, sem diferenciar
   maiúsculas de minúsculas.
4. **Ordenar reservas por número de dias (decrescente)** — reordena o vetor de
   reservas usando *selection sort*.
5. **Sair** — encerra o programa.

## Regras de negócio

- O vetor de reservas tem **capacidade fixa para 10 reservas**; ao atingir o limite,
  novos cadastros são bloqueados com aviso ao usuário.
- **Número de dias** não pode ser menor que 1.
- **Valor da diária** não pode ser negativo ou zero.
- Entradas inválidas (texto onde se espera número, campos vazios) são tratadas com
  nova tentativa, sem derrubar o programa.

## Estrutura do projeto

```
hotel-reservas/
├── src/
│   ├── Reserva.java          # Classe de domínio (encapsulamento, validações, toString)
│   └── SistemaReservas.java  # Classe principal: menu, cadastro, listagem, busca, ordenação
└── README.md
```

### Classe `Reserva`

- Atributos privados: `nomeHospede`, `tipoQuarto`, `numeroDias`, `valorDiaria`.
- Construtor completo + construtor sobrecarregado (apenas nome e tipo de quarto,
  aplicando valores padrão válidos).
- Getters e setters, com as validações de regra de negócio centralizadas nos setters.
- `calcularValorTotal()` — retorna `numeroDias * valorDiaria`.
- `toString()` — exibe todos os dados formatados, incluindo o valor total.

### Classe `SistemaReservas`

- Vetor fixo `Reserva[] reservas` (capacidade 10) + contador `totalReservas`.
- Menu principal em `do-while` + `switch-case`.
- Métodos auxiliares desacoplados para leitura/validação de entrada (`lerTexto`,
  `lerInteiroValidado`, `lerDoubleValidado`), listagem, busca (`while`) e ordenação
  (`for` aninhado — selection sort).

## Como executar

Pré-requisito: JDK 17+ instalado.

```bash
cd src
javac Reserva.java SistemaReservas.java
java SistemaReservas
```

## Testes realizados

O fluxo completo foi testado manualmente, cobrindo:

- Cadastro de múltiplas reservas e listagem com cálculo correto do valor total.
- Busca por nome (parcial, case-insensitive) com e sem resultados.
- Ordenação decrescente por número de dias.
- Validações: dias `< 1`, diária `<= 0`, entrada não numérica.
- Bloqueio de cadastro ao atingir a capacidade máxima de 10 reservas.
- Opções de menu inválidas.

Todos os cenários funcionaram conforme o esperado.

## Autor

Henrique — projeto do curso de Frontend Developer (EBAC).
