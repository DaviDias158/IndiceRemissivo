public class Node {
    int linha; //armazenar o número da linha do texto onde uma palavra foi encontrada. Ex: se a palavra aparece na linha 4, linha = 4
    Node proximo; //ponteiro da lista encadeada, se n houver ocorrencia sera null

    public Node(int linha) { //define como criar um objeto Node (é o construtor)
        this.linha = linha;
        this.proximo = null;
    }
}
