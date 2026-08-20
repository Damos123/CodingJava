package exercicios;

import java.util.Scanner;

public class Exercicio01Subtracao {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o primeiro numero: ");
        double primeiro = scanner.nextDouble();
        System.out.print("Digite o segundo numero: ");
        double segundo = scanner.nextDouble();

        System.out.println("Subtracao: " + (primeiro - segundo));
        }
    }
}
