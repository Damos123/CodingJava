# Exercicios de logica em Java

Projeto com 15 exercicios introdutorios de Java. Cada exercicio fica em um arquivo separado dentro de `src/exercicios`, com sua propria classe e metodo `main`.

## Requisitos

- JDK 8 ou superior instalado.
- Os comandos `java` e `javac` disponiveis no `PATH`.
- Entradas decimais devem ser digitadas usando ponto. Exemplo: `12.5`.

## Estrutura

```text
CodingJava/
|-- README.md
|-- .gitignore
`-- src/
    `-- exercicios/
        |-- Exercicio01Subtracao.java
        |-- Exercicio02Divisao.java
        |-- Exercicio03MediaAritmetica.java
        |-- Exercicio04Desconto.java
        |-- Exercicio05Salario.java
        |-- Exercicio06Comissao.java
        |-- Exercicio07MediaPonderada.java
        |-- Exercicio08AreaTriangulo.java
        |-- Exercicio09AreaQuadrado.java
        |-- Exercicio10ConversaoPes.java
        |-- Exercicio11Idade.java
        |-- Exercicio12CustoCarro.java
        |-- Exercicio13SalarioHoras.java
        |-- Exercicio14Energia.java
        `-- Exercicio15CelsiusFahrenheit.java
```

## Como compilar

Abra o terminal na pasta raiz do projeto e execute no PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path build | Out-Null
javac -d build (Get-ChildItem -Path src -Filter *.java -Recurse).FullName
```

No Prompt de Comando, use:

```bat
if not exist build mkdir build
javac -d build src\exercicios\*.java
```

## Como executar

Depois da compilacao, execute uma classe pelo nome completo. Por exemplo:

```powershell
java -cp build exercicios.Exercicio01Subtracao
```

Troque `Exercicio01Subtracao` pelo nome de qualquer outro arquivo. Cada programa solicita os dados no terminal e mostra o resultado.

## Explicacao dos exercicios

| Exercicio | Classe | O que faz | Formula principal |
|---|---|---|---|
| 1 | `Exercicio01Subtracao` | Subtrai o segundo numero do primeiro. | `primeiro - segundo` |
| 2 | `Exercicio02Divisao` | Divide o primeiro numero pelo segundo. | `primeiro / segundo` |
| 3 | `Exercicio03MediaAritmetica` | Calcula a media de tres notas. | `(nota1 + nota2 + nota3) / 3` |
| 4 | `Exercicio04Desconto` | Aplica desconto de 10% ao preco. | `preco * 0.90` |
| 5 | `Exercicio05Salario` | Soma 5% de gratificacao e desconta 7% de imposto. | `(base * 1.05) * 0.93` |
| 6 | `Exercicio06Comissao` | Calcula 4% de comissao e soma ao salario fixo. | `comissao = vendas * 0.04` |
| 7 | `Exercicio07MediaPonderada` | Calcula a media de tres notas com pesos. | `sum(nota * peso) / sum(peso)` |
| 8 | `Exercicio08AreaTriangulo` | Calcula a area de um triangulo. | `(base * altura) / 2` |
| 9 | `Exercicio09AreaQuadrado` | Calcula a area de um quadrado. | `lado * lado` |
| 10 | `Exercicio10ConversaoPes` | Converte pes para polegadas, jardas e milhas. | `12 pol/pe`, `3 pes/jarda`, `1760 jardas/milha` |
| 11 | `Exercicio11Idade` | Converte a idade em anos, meses, dias e semanas. | `anos * 12`, `anos * 365`, `anos * 52` |
| 12 | `Exercicio12CustoCarro` | Soma preco de fabrica, lucro e impostos. | `fabrica + lucro + impostos` |
| 13 | `Exercicio13SalarioHoras` | Calcula salario com base em horas e salario minimo. | `hora = minimo / 10`; imposto de `3%` |
| 14 | `Exercicio14Energia` | Calcula conta de energia e desconto de 15%. | `quilowatt = minimo / 5`; conta com desconto `* 0.85` |
| 15 | `Exercicio15CelsiusFahrenheit` | Converte Celsius para Fahrenheit. | `F = (9 * C) / 5 + 32` |

## Observacoes

- O exercicio 2 segue o enunciado e considera que o segundo numero sera diferente de zero.
- O exercicio 7 tambem considera que a soma dos pesos sera diferente de zero.
- O exercicio 11 usa as aproximacoes solicitadas: 365 dias e 52 semanas por ano.
- Os calculos monetarios sao exibidos com duas casas decimais usando `printf`.

## Licenca

Projeto educacional para praticar entrada de dados, operadores aritmeticos e calculos em Java.
