package Atividade_5;

import java.util.Scanner;

public class Questao_7 {
    public static void main(String[] args) {

        double[] notas = new double[5];
        double nota_soma = 0;

        Scanner ler = new Scanner(System.in);

        for (int i = 0; i < notas.length; i++){
            System.out.println("Digite sua " + (i + 1) + "° nota: ");
            double ler_notas = ler.nextDouble();
            nota_soma += ler_notas;
        }
        double media = nota_soma/5;

        if (media >= 7) {
            System.out.printf("Você foi aprovado e sua média é: %.2f",media);
        }
        if (media < 7) {
            System.out.printf("Você foi reprovado e sua média é %.2f: ",media);
        }
    }
}
