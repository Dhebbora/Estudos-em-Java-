public class Main {

    public static void main(String[] args) {

        String palavra = "arara";

        boolean resultado = ehPalindromo(palavra);

        System.out.println(resultado);
    }

    public static boolean ehPalindromo(String palavra){

        String invertida = new StringBuilder(palavra).reverse().toString();

        return palavra.equals(invertida);
    }
}