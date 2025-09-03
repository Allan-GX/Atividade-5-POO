package Atividade_5;

import java.util.Scanner;

public class Questao_6 {
    public static void main(String[] args) {

        int[] numeros = {4, 8, 15, 16, 23, 42};

        Scanner ler = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero_usu = ler.nextInt();

        for (int i=0;i<numeros.length;i++){
            if (numero_usu == numeros[i]){
                numero_usu = numeros[i];
                System.out.println(numero_usu + " está incluso.");
            }
        }
    }
}
