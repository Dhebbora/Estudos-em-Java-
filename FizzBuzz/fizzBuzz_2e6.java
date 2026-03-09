import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("Hello, World! Teste de FizzBuzz");
        fizzBuzz();
    }

    public static void fizzBuzz() {

        for (int i = 1; i <= 100; i++) {

            if (i % 2 == 0 && i % 6 == 0) {
                System.out.println("FizzBuzz");
            } 
            else if (i % 2 == 0) {
                System.out.println("Fizz");
            } 
            else if (i % 6 == 0) {
                System.out.println("Buzz");
            } 
            else {
                System.out.println(i);
            }
        }
    }
}