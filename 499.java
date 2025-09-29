import java.util.Scanner;

public class Exercicio499 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[5];
        
        System.out.println("Digite 5 números inteiros:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }
        
        int maior = encontrarMaior(vetor);
        int menor = encontrarMenor(vetor);
        
        System.out.println("\nMaior elemento: " + maior);
        System.out.println("Menor elemento: " + menor);
        
        scanner.close();
    }
    
    public static int encontrarMaior(int[] vetor) {
        int maior = vetor[0];
        
        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }
        
        return maior;
    }
    
    public static int encontrarMenor(int[] vetor) {
        int menor = vetor[0];
        
        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }
        
        return menor;
    }
}