public class exercicio6 {
    public static void main(String[] args) {
        // Declarando as variáveis
        int a = 5;
        int b = 10;

        // Imprimindo os valores antes da troca
        System.out.println("Antes da troca:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Trocando os valores usando uma variável auxiliar
        int temp = a;
        a = b;
        b = temp;

        // Imprimindo os valores depois da troca
        System.out.println("\nDepois da troca:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}


