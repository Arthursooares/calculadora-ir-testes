# Calculadora de Imposto de Renda - Testes de Software

Projeto acadêmico desenvolvido para a disciplina de Qualidade e Testes de Software.

## Objetivo

Implementar um algoritmo simples para cálculo do Imposto de Renda mensal, considerando faixas de rendimento e descontos definidos na especificação do trabalho.

O projeto também contém testes unitários utilizando JUnit, com base em:

- Partição de Classes de Equivalência;
- Análise de Valor Limite;
- Caminhos independentes do Grafo de Fluxo de Controle.

## Tabela considerada

| Renda mensal | Regra aplicada |
|---|---|
| Até R$ 5.000,00 | Isenção total |
| Até R$ 5.500,00 | Alíquota de 27,5% com desconto de 75% |
| Até R$ 6.000,00 | Alíquota de 27,5% com desconto de 50% |
| Até R$ 6.500,00 | Alíquota de 27,5% com desconto de 25% |
| Até R$ 7.350,00 | Alíquota de 27,5% com desconto de 10% |
| Acima de R$ 7.350,00 | Alíquota integral de 27,5% |

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5

## Estrutura do projeto

```text
calculadora-ir-testes/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── CalculadoraIR.java
    └── test/
        └── java/
            └── CalculadoraIRTest.java