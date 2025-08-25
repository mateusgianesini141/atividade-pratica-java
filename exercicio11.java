import java.util.Scanner;
public class exercicio11 {
    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário que digite um número inteiro
        System.out.print("Digite um número inteiro para ver a tabuada: ");
        int numero = scanner.nextInt();

        // Imprime a tabuada de 1 a 10
        System.out.println("Tabuada de " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        scanner.close();
    }
}


