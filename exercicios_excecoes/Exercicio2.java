import java.io.IOException;
import java.io.FileReader;

public class Exercicio2 {
    
    public void abrirArquivo(String caminho) throws IOException {
        FileReader arquivo = new FileReader(caminho);
        arquivo.close();
    }
    
    public static void main(String[] args) {
        Exercicio2 obj = new Exercicio2();
        
        try {
            obj.abrirArquivo("arquivo_inexistente.txt");
            System.out.println("Arquivo aberto com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao abrir arquivo: " + e.getMessage());
        }
    }
}