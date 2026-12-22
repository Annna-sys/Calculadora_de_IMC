# Calculadora de IMC

Programa de console em Java que calcula o IMC (Índice de Massa Corporal), classifica o resultado em faixas e estima o peso ideal de acordo com o sexo.

Projeto desenvolvido para praticar os conceitos iniciais da linguagem Java, com destaque para as estruturas de decisão.

## Funcionalidades

- **Cálculo do IMC**: a partir do peso e da altura informados.
- **Classificação**: indica em qual faixa o IMC se encontra (abaixo do peso, normal, sobrepeso ou obesidade).
- **Peso ideal**: estima o peso ideal usando a fórmula de Lorentz, que leva o sexo em conta.

## Conceitos de Java aplicados

- Estrutura de uma aplicação Java (classe e método `main`)
- Variáveis e tipos básicos (`double` e `int`)
- Entrada de dados com `Scanner` (`nextDouble` e `nextInt`)
- Expressões aritméticas
- **Estruturas de decisão** (`if` / `else if` / `else`)
- Saída de dados formatada com `printf` (`%.2f`, `%.1f`)

## Fórmulas utilizadas

IMC:
```
imc = peso / (altura * altura)
```

Peso ideal (fórmula de Lorentz, com a altura em centímetros):
```
Homem:  altura_cm - 100 - ((altura_cm - 150) / 4)
Mulher: altura_cm - 100 - ((altura_cm - 150) / 2.5)
```

## Faixas de classificação do IMC (OMS)

- Abaixo de 18.5: Abaixo do peso
- De 18.5 a 25: Peso normal
- De 25 a 30: Sobrepeso
- 30 ou mais: Obesidade

## Como executar

**Pelo IntelliJ IDEA:** abra o projeto e rode a classe `Main` (botão de play ou `Shift + F10`).

**Pelo terminal:**

1. Tenha o JDK instalado (versão 21 ou superior).
2. Compile:
   ```
   javac Main.java
   ```
3. Execute:
   ```
   java Main
   ```

Use ponto nos números decimais (ex: `1.70`) e número inteiro na opção de sexo (`1` ou `2`).

## Exemplo de uso

```
qual é a altura?1.70
qual é o peso?70
O seu IMC e 24.22
Digite 1 para masculino ou 2 para feminino: 1
Seu peso ideal e 65.0 kg
Peso normal
```

## Observação

A estimativa de peso ideal é apenas uma referência baseada na fórmula de Lorentz e não substitui a avaliação de um profissional de saúde ou nutrição.

## Autora

Anna Clara Santos Cavalcante
[github.com/Annna-sys](https://github.com/Annna-sys)
