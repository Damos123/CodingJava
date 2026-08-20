package exercicios;

import java.util.Scanner;

public class Exercicio11Idade {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = scanner.nextInt();
        System.out.print("Digite o ano atual: ");
        int anoAtual = scanner.nextInt();

        int idadeAnos = anoAtual - anoNascimento;
        System.out.println("Idade em anos: " + idadeAnos);
        System.out.println("Idade em meses: " + (idadeAnos * 12L));
        System.out.println("Idade em dias: " + (idadeAnos * 365L));
        System.out.println("Idade em semanas: " + (idadeAnos * 52L));
        }
    }
}
