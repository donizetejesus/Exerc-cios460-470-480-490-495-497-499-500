public class Exercicio490 {
    public static void main(String[] args) {
        String[] palavras = {"casa", "carro", "gato", "cachorro", "computador"};
        
        System.out.println("Palavras originais:");
        exibirVetor(palavras);
        
        // Substituindo 'c' por '*'
        for (int i = 0; i < palavras.length; i++) {
            palavras[i] = substituirCaractere(palavras[i], 'c', '*');
        }
        
        System.out.println("\nPalavras após substituição:");
        exibirVetor(palavras);
    }
    
    public static String substituirCaractere(String str, char original, char substituto) {
        return str.replace(original, substituto);
    }
    
    public static void exibirVetor(String[] vetor) {
        for (String elemento : vetor) {
            System.out.println(elemento);
        }
    }
}