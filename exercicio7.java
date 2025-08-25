public class exercicio7 {
    
 public static void main(String[] args) {
        // Declarando três variáveis do tipo double com valores de notas
        double nota1 = 8.5;
        double nota2 = 6.0;
        double nota3 = 7.5;

        // Calculando a média
        double media = (nota1 + nota2 + nota3) / 3;

        // Imprimindo a média
        System.out.println("Média: " + media);

        // Verificando se foi aprovado ou reprovado
        if (media >= 7.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }
}

