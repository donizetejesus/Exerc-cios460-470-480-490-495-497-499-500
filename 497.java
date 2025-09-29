import java.util.Scanner;

public class Exercicio497 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[10];
        
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }
        
        ordenarVetor(vetor);
        
        System.out.println("\nVetor ordenado:");
        for (int numero : vetor) {
            System.out.print(numero + " ");
        }
        
        scanner.close();
    }
    
    public static void ordenarVetor(int[] vetor) {
        // Selection Sort
        for (int i = 0; i < vetor.length - 1; i++) {
            int menorIndex = i;
            
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[j] < vetor[menorIndex]) {
                    menorIndex = j;
                }
            }
            
            // Troca
            int temp = vetor[menorIndex];
            vetor[menorIndex] = vetor[i];
            vetor[i] = temp;
        }
    }
}