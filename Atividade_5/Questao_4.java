package Atividade_5;

import java.util.Scanner;

public class Questao_4 {
    public static void main(String[] args) {

        int[] numeros = new int[6];

        Scanner ler = new Scanner(System.in);

        for (int i = 0; i <= 5; i++) {
            System.out.println("Digite o " + (i + 1) + "° numero: ");
            int escolha = ler.nextInt();
            numeros[i] = escolha;
        }

        int maior = numeros[0];
        int menor = numeros[0];
        for (int i = 1;i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        System.out.println("O maior número é: " + maior);
        System.out.println("O menor número é: " + menor);
    }
}
