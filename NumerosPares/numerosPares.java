import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("Hello, World! Removendo numeros Duplicados");
        List<Integer> numeros = Arrays.asList(1,2,3,14,15,17,18,22,21,33,55,66,78,10);
        List<Integer> pares = numerosPares(numeros);
        System.out.println(pares);
    }

    public static List<Integer> numerosPares(List<Integer> numeros) {
      
      List<Integer> pares = new ArrayList<>();
      
            for(int n : numeros){
            if(n % 2 == 0){
                pares.add(n);
            }
        }

        return pares;
    }

}