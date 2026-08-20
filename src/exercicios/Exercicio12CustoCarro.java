package exercicios;

import java.util.Scanner;

public class Exercicio12CustoCarro {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o preco de fabrica: R$ ");
        double precoFabrica = scanner.nextDouble();
        System.out.print("Digite o percentual de lucro: ");
        double percentualLucro = scanner.nextDouble();
        System.out.print("Digite o percentual de impostos: ");
        double percentualImpostos = scanner.nextDouble();

        double lucro = precoFabrica * percentualLucro / 100;
        double impostos = precoFabrica * percentualImpostos / 100;
        double precoFinal = precoFabrica + lucro + impostos;

        System.out.printf("Lucro do distribuidor: R$ %.2f%n", lucro);
        System.out.printf("Impostos: R$ %.2f%n", impostos);
        System.out.printf("Preco final: R$ %.2f%n", precoFinal);
        }
    }
}
