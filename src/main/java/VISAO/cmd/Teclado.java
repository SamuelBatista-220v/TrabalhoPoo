package VISAO.cmd;

import MODEL.Cliente;
import MODEL.Especie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

//funçao auxiliar para o teclado e todas as verificaçoes seguindo a boa programaçao
public class Teclado {

    private static final Scanner SCANNER = new Scanner(System.in);

    // Formato brasileiro estrito:
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return SCANNER.nextLine().trim();
    }

    //usado na opçao de menu e no que precisar
    public int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido,.");
            }
        }
    }

    //usado no valor do pgamento
    public double lerDouble(String mensagem) {
        while (true) {
            try {
                // aceita vírgula ou ponto como separador decimal
                return Double.parseDouble(lerTexto(mensagem).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido, digite um número (ex: 49,90).");
            }
        }
    }


     //Le uma data no formato dd/MM/yyyy, tratando a exceção de conversão.

    public LocalDate lerData(String mensagem) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(mensagem), FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    /**
     * Lê um telefone no formato (dd) ddddd-dddd.
     */
    public String lerTelefone(String mensagem) {
        while (true) {
            String telefone = lerTexto(mensagem);
            try {
                if (!Cliente.telefoneValido(telefone)) {
                    throw new IllegalArgumentException("Telefone inválido.");
                }
                return telefone;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Use o formato (dd) ddddd-dddd.");
            }
        }
    }

      //emp2
     //mostra as especies aceitas e repete ate o usuário escolher uma delas.

    public Especie lerEspecie(String mensagem) {
        Especie[] especies = Especie.values();
        for (int i = 0; i < especies.length; i++) {
            System.out.println((i + 1) + " - " + especies[i]);
        }
        while (true) {
            int opcao = lerInt(mensagem);
            if (opcao >= 1 && opcao <= especies.length) {
                return especies[opcao - 1];
            }
            System.out.println("Opção inválida.");
        }
    }

    public static String formatarData(LocalDate data) {
        return data.format(FORMATO_DATA);
    }
}
