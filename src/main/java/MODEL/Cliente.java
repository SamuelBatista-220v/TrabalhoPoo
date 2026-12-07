package MODEL;

import java.util.Objects;


public class Cliente {

    private String nome;
    private int id;
    private String telefone;

    public Cliente() {
    }

    public Cliente(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        setTelefone(telefone); // tem que verificado o formato
    }


    // Formato correto para telefone (dd) ddddd-dddd
    public static final String FORMATO_TELEFONE = "\\(\\d{2}\\) \\d{5}-\\d{4}";

    /**
     * verificador do formato
     */
    public static boolean telefoneValido(String telefone) {
        return telefone != null && telefone.matches(FORMATO_TELEFONE);
    }


    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }


    public void setTelefone(String telefone) {
        if (!telefoneValido(telefone)) {
            throw new IllegalArgumentException(  //do proprio java
                    "Telefone invalido. Use o formato (dd) ddddd-dddd.");
        }
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    // Dois clientes são iguais se tiverem o mesmo id
    //serve para verificar ja que mesmo tendo dois cadastros ainda assim seria a mesma pessoa
    // por exemplo cada pet tem seu proprio id mas um unico dono
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        return id == ((Cliente) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Cliente [" + id + "] " + nome + " - " + telefone;
    }
}
