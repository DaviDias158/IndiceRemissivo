//Lista Encadeada

public class ListaSimplesmenteEncadeada {
    private Node primeiro;

    public ListaSimplesmenteEncadeada() {
        primeiro = null;
    }

    public void adicionar(int linha) {
        if (contem(linha)) {
            return;  // Não insere duplicado
        }

        Node novo = new Node(linha);

        // Caso a lista esteja vazia ou o novo é menor que o primeiro
        if (primeiro == null || linha < primeiro.linha) {
            novo.proximo = primeiro;
            primeiro = novo;
        } else {
            // Percorre até achar a posição certa
            Node atual = primeiro;
            while (atual.proximo != null && atual.proximo.linha < linha) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            atual.proximo = novo;
        }
    }

    private boolean contem(int linha) {
        Node atual = primeiro;
        while (atual != null) {
            if (atual.linha == linha) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node atual = primeiro;
        while (atual != null) {
            sb.append(atual.linha).append(" ");
            atual = atual.proximo;
        }
        return sb.toString().trim();
    }
}
