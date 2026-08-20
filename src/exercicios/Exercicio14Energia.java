package exercicios;

import java.util.Scanner;

public class Exercicio14Energia {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o valor do salario minimo: R$ ");
        double salarioMinimo = scanner.nextDouble();
        System.out.print("Digite a quantidade de quilowatts consumida: ");
        double consumo = scanner.nextDouble();

        double valorQuilowatt = salarioMinimo / 5;
        double valorConta = consumo * valorQuilowatt;
        double valorComDesconto = valorConta * 0.85;

        System.out.printf("Valor de cada quilowatt: R$ %.2f%n", valorQuilowatt);
        System.out.printf("Valor da conta: R$ %.2f%n", valorConta);
        System.out.printf("Valor com desconto de 15%%: R$ %.2f%n", valorComDesconto);
        }
    }
}
