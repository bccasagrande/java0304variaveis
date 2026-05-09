package exercicios;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.print("Salário: ");
        float salario = leia.nextFloat();

        System.out.print("Abono: ");
        float abono = leia.nextFloat();

        float novoSalario = salario + abono;

        System.out.printf("Novo Salário: %.2f%n", novoSalario);

        leia.close();
    }
}
