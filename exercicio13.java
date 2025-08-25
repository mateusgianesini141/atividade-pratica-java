import java.util.ArrayList;
public class exercicio13 {
public static void main(String[] args) {
        // 1. Cria uma lista de nomes
        ArrayList<String> nomes = new ArrayList<>();

        // 2. Adiciona 5 nomes à lista
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carlos");
        nomes.add("Diana");
        nomes.add("Eduardo");

        // 3. Exibe todos os nomes da lista
        System.out.println("Lista de nomes:");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        // 4. Remove um nome da lista
        nomes.remove("Carlos"); // você pode trocar por qualquer nome da lista

        // 5. Exibe novamente a lista após a remoção
        System.out.println("\nLista após remoção:");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        // 6. Mostra quantos nomes restaram na lista
        System.out.println("\nQuantidade de nomes restantes: " + nomes.size());
    }
}

    

