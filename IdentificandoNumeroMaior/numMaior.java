import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("Hello, World! Criando um Identificador de numero maior");
        int[] numeros = {3,7,2,9,5, 1, 18, 22};
        int maior = maiorNumero(numeros);
        System.out.println("Maior VAI RECEBER: " + maior);

        System.out.println("----------------------------------");
        System.out.println("Maior número: " + maior);
        System.out.println("----------------------------------");

    }

    public static int maiorNumero(int[] numeros) {

        int maiorValor = numeros[0];
        System.out.println("Quem é maiorValor? " + maiorValor);
        for (int n : numeros) {
          System.out.println("--------------------");
          System.out.println( "E agora N é= " + n);
          System.out.println("--------------------");
          System.out.println( n + " é maior que " + maiorValor + " ? ");

            if (n > maiorValor) {
                maiorValor = n;
                System.out.println("Sim, Sim é então maiorValor recebe N= " + maiorValor);
            }else{
              System.out.println("Não, não é, " + n  + " é menor ou Igual a " + maiorValor);
            }
        }

        return maiorValor;
    }
}