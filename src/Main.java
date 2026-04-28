import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva a palavra!");
        String frase = scanner.nextLine();
        char[] caracteres = frase.toCharArray();
        System.out.println();
        System.out.println("A palavra foi: \n" + String.valueOf(caracteres));
        System.out.println("A palavra invertida é: ");
            for (int i = caracteres.length - 1; i >= 0; i--) {
                System.out.print(String.valueOf(caracteres[i]));
            }
        System.out.println();
    }
}