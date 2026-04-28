import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Insira o tamanho do vetor: ");
        int tam = Integer.parseInt(scanner.nextLine());
        int[] vetor = new int[tam];

        System.out.println("Alocando posições no vetor");
        for (int i = 0; i < tam;i++){
            vetor[i] = random.nextInt(100);
        }
        for (int i = 0; i < tam;i++) {
            for (int j = i; j < tam; j++) {
                if (vetor[j] < vetor[i]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
        exibeVetor(vetor);
        char[] vogais = {'a','e','i','o','u'};
        System.out.println("Digite um texto: ");
        String texto = scanner.nextLine();
        int cont = 0;
        char[] caracteres = texto.toCharArray();
        for (int i = 0; i < caracteres.length; i++) {
            for (int j = 0; j <vogais.length; j++)
                if (caracteres[i] == vogais[j]) {
                    cont++;
                }
        }
        System.out.println(cont);




    }
    public static void exibeVetor(int[] vector){
        for (int i = 0; i < vector.length;i++){
            System.out.println(vector[i]);
        }
    }
}