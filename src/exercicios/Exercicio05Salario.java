package exercicios;

import java.util.Scanner;

public class Exercicio05Salario {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o salario base: R$ ");
        double salarioBase = scanner.nextDouble();
        double gratificacao = salarioBase * 0.05;
        double salarioComGratificacao = salarioBase + gratificacao;
        double imposto = salarioComGratificacao * 0.07;
        double salarioAReceber = salarioComGratificacao - imposto;

        System.out.printf("Gratificacao: R$ %.2f%n", gratificacao);
        System.out.printf("Imposto: R$ %.2f%n", imposto);
        System.out.printf("Salario a receber: R$ %.2f%n", salarioAReceber);
        }
    }
}
