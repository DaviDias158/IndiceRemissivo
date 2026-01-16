import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            TabelaHash tabela = new TabelaHash();

            // Leitura do texto
            BufferedReader texto = new BufferedReader(new FileReader("C:\\Users\\david\\IdeaProjects\\Estrutura AV3\\src\\arquivos\\texto.txt"));
            String linha;
            int numLinha = 1;

            while ((linha = texto.readLine()) != null) {
                String[] palavras = linha.split("[^\\p{L}-]+");
                for (String palavra : palavras) {
                    if (!palavra.isEmpty()) {
                        tabela.inserir(palavra.toLowerCase(), numLinha);
                    }
                }
                numLinha++;
            }
            texto.close();

            // Leitura das palavras-chave
            BufferedReader chaves = new BufferedReader(new FileReader("C:\\Users\\david\\IdeaProjects\\Estrutura AV3\\src\\arquivos\\chaves.txt"));
            String linhaChaves = chaves.readLine();  // lê a única linha
            chaves.close();

            String[] palavrasChave = linhaChaves.split("\\s*,\\s*"); // separa por vírgula e remove espaços

            // Gerar índice remissivo
            String indiceRemissivo = tabela.gerarIndiceRemissivo(palavrasChave);

            // Escrever saída
            BufferedWriter saida = new BufferedWriter(new FileWriter("C:\\Users\\david\\IdeaProjects\\Estrutura AV3\\src\\arquivos\\indice_remissivo.txt"));
            saida.write(indiceRemissivo);
            saida.close();

            System.out.println("Índice remissivo gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
