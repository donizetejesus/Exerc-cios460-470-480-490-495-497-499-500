import java.util.Scanner;

public class Exercicio480 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        
        int numeroInvertido = inverterNumero(numero);
        System.out.println("Número invertido: " + numeroInvertido);
        
        scanner.close();
    }
    
    public static int inverterNumero(int num) {
        int invertido = 0;
        
        while (num != 0) {
            int digito = num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }
        
        return invertido;
    }
}