package Atividade_5;

import java.util.Scanner;

public class Questao_2 {
    public static void main(String[] args) {

        int[] numeros = {5, 15, 25, 35, 45};

        Scanner ler = new Scanner(System.in);

        System.out.println("Digite a posição que deseja ver: ");
        int opcao = ler.nextInt();

        switch (opcao) {
            case 0 -> System.out.println(numeros[0]);
            case 1 -> System.out.println(numeros[1]);
            case 2 -> System.out.println(numeros[2]);
            case 3 -> System.out.println(numeros[3]);
            case 4 -> System.out.println(numeros[4]);
        }

    }
}
