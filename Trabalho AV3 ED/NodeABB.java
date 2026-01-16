public class NodeABB {
    Palavra palavra;
    NodeABB esquerda, direita;

    public NodeABB(Palavra palavra) {
        this.palavra = palavra;
        this.esquerda = this.direita = null;
    }
}
