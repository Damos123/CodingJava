package exercicios;

import java.util.Scanner;

public class Exercicio13SalarioHoras {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        System.out.print("Digite o numero de horas trabalhadas: ");
        double horas = scanner.nextDouble();
        System.out.print("Digite o valor do salario minimo: R$ ");
        double salarioMinimo = scanner.nextDouble();

        double valorHora = salarioMinimo / 10;
        double salarioBruto = horas * valorHora;
        double imposto = salarioBruto * 0.03;
        double salarioAReceber = salarioBruto - imposto;

        System.out.printf("Valor da hora: R$ %.2f%n", valorHora);
        System.out.printf("Salario bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Imposto: R$ %.2f%n", imposto);
        System.out.printf("Salario a receber: R$ %.2f%n", salarioAReceber);
        }
    }
}
