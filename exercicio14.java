import java.util.ArrayList;
import java.util.List;
public class exercicio14 {
   

    public static void main(String[] args) {
        // 1. Cria uma lista de produtos
        List<String> produtos = new ArrayList<>();

        // 2. Adiciona 6 produtos à lista
        produtos.add("Arroz");
        produtos.add("Feijão");
        produtos.add("Leite");
        produtos.add("Pão");
        produtos.add("Café");
        produtos.add("Açúcar");

        // 3. Exibe a lista completa numerada
        System.out.println("Lista de Compras:");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println((i + 1) + ". " + produtos.get(i));
        }

        // 4. Verifica se um produto específico está na lista
        String produtoProcurado = "Leite";
        if (produtos.contains(produtoProcurado)) {
            System.out.println("\nO produto \"" + produtoProcurado + "\" está na lista.");
        } else {
            System.out.println("\nO produto \"" + produtoProcurado + "\" não está na lista.");
        }

        // 5. Substitui um produto por outro
        produtos.remove("Pão");
        produtos.add("Farinha");

        // 6. Exibe o primeiro e o último item da lista
        if (!produtos.isEmpty()) {
            System.out.println("\nPrimeiro item: " + produtos.get(0));
            System.out.println("Último item: " + produtos.get(produtos.size() - 1));
        }

        // 7. Limpa toda a lista e confirma que está vazia
        produtos.clear();
        System.out.println("\nLista limpa. Está vazia? " + produtos.isEmpty());
    }
}


