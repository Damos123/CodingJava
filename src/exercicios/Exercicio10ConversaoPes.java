package exercicios;

import java.util.Scanner;

public class Exercicio10ConversaoPes {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite a medida em pes: ");
        double pes = scanner.nextDouble();
        double polegadas = pes * 12;
        double jardas = pes / 3;
        double milhas = jardas / 1760;

        System.out.println("Polegadas: " + polegadas);
        System.out.println("Jardas: " + jardas);
        System.out.println("Milhas: " + milhas);
        }
    }
}
