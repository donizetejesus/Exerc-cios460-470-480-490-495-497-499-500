import java.util.Scanner;

public class Exercicio500 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[5];
        
        System.out.println("Digite 5 números inteiros:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }
        
        System.out.print("\nDigite o número a ser pesquisado: ");
        int numeroPesquisa = scanner.nextInt();
        
        int posicao = pesquisarNumero(vetor, numeroPesquisa);
        
        if (posicao != -1) {
            System.out.println("Número encontrado na posição: " + posicao);
        } else {
            System.out.println("Número não encontrado no vetor.");
        }
        
        scanner.close();
    }
    
    public static int pesquisarNumero(int[] vetor, int numero) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == numero) {
                return i;
            }
        }
        return -1; // Não encontrado
    }
}