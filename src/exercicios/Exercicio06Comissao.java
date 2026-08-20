package exercicios;

import java.util.Scanner;

public class Exercicio06Comissao {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o salario fixo: R$ ");
        double salarioFixo = scanner.nextDouble();
        System.out.print("Digite o valor das vendas: R$ ");
        double vendas = scanner.nextDouble();

        double comissao = vendas * 0.04;
        double salarioFinal = salarioFixo + comissao;

        System.out.printf("Comissao: R$ %.2f%n", comissao);
        System.out.printf("Salario final: R$ %.2f%n", salarioFinal);
        }
    }
}
