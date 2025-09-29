import java.util.Scanner;

public class Exercicio460 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();
            
            int dobro = calcularDobro(numero);
            System.out.println("O dobro de " + numero + " é " + dobro);
        }
        
        scanner.close();
    }
    
    public static int calcularDobro(int num) {
        return num * 2;
    }
}