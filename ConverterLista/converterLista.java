import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(Arrays.asList(1,2,3,4));

        Collections.reverse(numeros);

        System.out.println(numeros);
    }
}