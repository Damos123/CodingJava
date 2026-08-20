package exercicios;

import java.util.Scanner;

public class Exercicio15CelsiusFahrenheit {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (9 * celsius) / 5 + 32;

        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
        }
    }
}
