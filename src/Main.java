import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o tamanho do vetor: ");
        int tam = Integer.parseInt(scanner.nextLine());
        int[] vetor = new int[tam];
        System.out.println("Insira os elementos do vetor: ");
        for (int i = 0; i < tam;i++){
            vetor[i] = scanner.nextInt();
        }


        for (int i = 0; i < tam; i++) {
            if (vetor[i] % 2 == 0) {
                vetor[i] = vetor[i] * 2;
            } else if (vetor[i] % 2 == 1) {
                vetor[i] = (int) Math.pow(vetor[i], 2);
            }

        }
        exibeVetor(vetor);

    }
    public static void exibeVetor (int[] vector) {
        for (int i = 0; i < vector.length; i++){
            System.out.println(vector[i]);
        }
    }
}