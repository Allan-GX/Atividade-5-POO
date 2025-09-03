package Atividade_5;

import java.util.Scanner;

public class Questao_9 {
    public static void main(String[] args) {
        int[] numeros = {1,2,3,4,5};

        Scanner ler = new Scanner(System.in);

        System.out.println("Digite um número:");
        int usu_num = ler.nextInt();

        for (int i=0;i<numeros.length;i++){
            int multi_atual = numeros[i] * usu_num;
            System.out.println("Por " + numeros[i] + " = " + multi_atual);
        }
    }
}
