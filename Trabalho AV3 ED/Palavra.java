public class Palavra {
    String texto;
    ListaSimplesmenteEncadeada ocorrencias;

    public Palavra(String texto) {
        this.texto = texto;
        this.ocorrencias = new ListaSimplesmenteEncadeada();
    }

    public void adicionarOcorrencia(int linha) {
        ocorrencias.adicionar(linha);
    }

    public String toString() {
        return texto + " " + ocorrencias.toString();
    }
}