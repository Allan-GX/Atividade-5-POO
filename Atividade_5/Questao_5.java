package Atividade_5;

public class Questao_5 {
    public static void main(String[] args) {

        int[] numeros =  {2, 5, 8, 10, 15, 18};

        for (int i=0;i< numeros.length; i++){
            if (numeros[i] % 2 == 0){
                System.out.println("numero par:" + numeros[i]);
            }
        }
    }
}
