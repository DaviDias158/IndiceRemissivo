public class TabelaHash {
    private ABB[] tabela;

    public TabelaHash() {
        tabela = new ABB[26]; // A-Z
        for (int i = 0; i < 26; i++) {
            tabela[i] = new ABB();
        }
    }

    private int hash(String palavra) {
        char c = palavra.toUpperCase().charAt(0);

        // Se for uma letra A-Z normal
        if (c >= 'A' && c <= 'Z') {
            return c - 'A';
        }

        // Para letras especiais ou acentuadas, vamos mandar tudo pro último índice
        return 25;
    }

    public Palavra buscar(String palavra) {
        int indice = hash(palavra);
        return tabela[indice].buscar(palavra);
    }

    public void inserir(String palavraTexto, int linha) {
        int indice = hash(palavraTexto);
        Palavra palavra = tabela[indice].buscar(palavraTexto);
        if (palavra == null) {
            palavra = new Palavra(palavraTexto);
            palavra.adicionarOcorrencia(linha);
            tabela[indice].inserir(palavra);
        } else {
            palavra.adicionarOcorrencia(linha);
        }
    }

    // Função para ordenar vetor de Strings (bubble sort)
    private void ordenar(String[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[i].compareToIgnoreCase(vetor[j]) > 0) {
                    // troca
                    String temp = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = temp;
                }
            }
        }
    }

    public String gerarIndiceRemissivo(String[] palavrasChave) {
        ordenar(palavrasChave);  // Ordena as palavras-chave antes de gerar o índice
        StringBuilder sb = new StringBuilder();
        for (String chave : palavrasChave) {
            Palavra palavra = buscar(chave);
            if (palavra != null) {
                sb.append(palavra.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
