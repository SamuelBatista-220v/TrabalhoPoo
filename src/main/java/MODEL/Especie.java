package MODEL;

import java.text.Normalizer;


public enum Especie {

    CAO("Cão"),
    GATO("Gato"),
    PASSARO("Pássaro"),
    PEIXE("Peixe");


    private final String nome;

    Especie(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }


    public static Especie doTexto(String texto) {
        // remove os acentos: "Pássaro" vira "Passaro"
        String semAcento = Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return Especie.valueOf(semAcento.toUpperCase());
    }
    // o normalizer poderia ser evitado se cao gato e peixe estivessem sem acento, acabou dando erro por isso
    //mas ja que implementei isso vou deixar

    //trim(), que tira espaços sobrando no começo e no fim;
    //toUpperCase(), que deixa o texto em maiúsculas, então cao, Cao e CAO funcionam;
    //valueOf, que faz a conversão.

    //values() devolve um vetor com todas as constantes (CAO, GATO, PASSARO, PEIXE)
    // Está no Teclado.lerEspecie, que usa Especie.values() para montar o menu numerado.

    //valueOf(String) converte um texto exatamente igual ao nome da constante (por exemplo "CAO")
    // na constante. Está dentro do Especie.doTexto,

    //O PetRepository lê cada linha do pets.txt, separa pelo ; e pega a terceira coluna (campos[2], a espécie).
    // Ele entrega esse texto ao doTexto, que limpa o texto e chama o valueOf.

    @Override
    public String toString() {
        return nome;
    }
}
