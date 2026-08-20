package exercicios;

import java.util.Scanner;

public class Exercicio09AreaQuadrado {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o lado do quadrado: ");
        double lado = scanner.nextDouble();

        double area = lado * lado;
        System.out.println("Area do quadrado: " + area);
        }
    }
}
