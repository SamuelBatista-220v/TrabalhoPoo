package REPOSITORY;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;


  //Classe auxiliar usada  para ler os arquivos texto

public class LeitorArquivo {

    private LeitorArquivo() {
    }

    public static List<String[]> lerLinhas(String caminho) {
        List<String[]> linhas = new ArrayList<>();
        try (BufferedReader leitor = abrir(caminho)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.toLowerCase().startsWith("id;")) {
                    continue;
                }
                linhas.add(linha.split(";"));
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo " + caminho + ": " + e.getMessage());
        }
        return linhas;
    }

    // Abre o arquivo pelo caminho no disco ou, se não existir, pelo classpath (resources)
    private static BufferedReader abrir(String caminho) throws IOException {
        Path arquivo = Path.of(caminho);
        if (Files.exists(arquivo)) {
            return Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
        }
        InputStream entrada = LeitorArquivo.class.getClassLoader().getResourceAsStream(caminho);
        if (entrada == null) {
            throw new IOException("arquivo não encontrado");
        }
        return new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8));
    }
}
