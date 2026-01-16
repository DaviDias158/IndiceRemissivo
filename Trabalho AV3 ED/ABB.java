public class ABB {
    private NodeABB raiz;

    public ABB() {
        raiz = null;
    }

    public Palavra buscar(String texto) {
        return buscarRec(raiz, texto);
    }

    private Palavra buscarRec(NodeABB no, String texto) {
        if (no == null) return null;
        int cmp = texto.compareToIgnoreCase(no.palavra.texto);
        if (cmp == 0) return no.palavra;
        else if (cmp < 0) return buscarRec(no.esquerda, texto);
        else return buscarRec(no.direita, texto);
    }

    public void inserir(Palavra palavra) {
        raiz = inserirRec(raiz, palavra);
    }

    private NodeABB inserirRec(NodeABB no, Palavra palavra) {
        if (no == null) return new NodeABB(palavra);
        int cmp = palavra.texto.compareToIgnoreCase(no.palavra.texto);
        if (cmp < 0) no.esquerda = inserirRec(no.esquerda, palavra);
        else if (cmp > 0) no.direita = inserirRec(no.direita, palavra);
        return no;
    }

    public void emOrdem(StringBuilder sb) {
        emOrdemRec(raiz, sb);
    }

    private void emOrdemRec(NodeABB no, StringBuilder sb) {
        if (no != null) {
            emOrdemRec(no.esquerda, sb);
            sb.append(no.palavra.toString()).append("\n");
            emOrdemRec(no.direita, sb);
        }
    }
}
