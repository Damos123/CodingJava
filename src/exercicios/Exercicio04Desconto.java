package exercicios;

import java.util.Scanner;

public class Exercicio04Desconto {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o preco do produto: R$ ");
        double preco = scanner.nextDouble();
        double novoPreco = preco * 0.90;

        System.out.printf("Novo preco com desconto de 10%%: R$ %.2f%n", novoPreco);
        }
    }
}
