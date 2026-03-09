import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("Hello, World! Removendo numeros Duplicados");
        List<Integer> numeros = Arrays.asList(1,52,2,3,3,4,5);
        removerDuplicados(numeros);
    }

    public static void removerDuplicados(List<Integer> numeros) {
      
      
    //mantendo a ordem da lista   
     Set<Integer> semDuplicados = new LinkedHashSet<>(numeros);
     
    //Mantendo em orem crescente a lista
    //Set<Integer> semDuplicados = new HashSet<>(numeros);

      
      System.out.println(semDuplicados);
      
    }

}