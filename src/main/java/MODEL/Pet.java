package MODEL;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Objects;


 //Representa um animal atendido pelo petshop.
 //Composição com Cliente: um Pet não existe sem o seu dono.

public class Pet {

    private int id;
    private String nome;
    private Especie especie;
    private String raca;
    private Cliente cliente;
    private LocalDate nascimento;


    public Pet() {
        this.cliente = new Cliente();
    }

    public Pet(int id, String nome, Especie especie, String raca,
               LocalDate nascimento, Cliente cliente) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.nascimento = nascimento;
        this.cliente = cliente;
    }

    //calculo da idade,
    public int getIdade() {
        if (nascimento == null) return 0;
        return Period.between(nascimento, LocalDate.now()).getYears();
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

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }
    public Especie getEspecie() {
        return especie;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
    public String getRaca() {
        return raca;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }
    public LocalDate getNascimento() {
        return nascimento; }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Cliente getCliente() {
        return cliente;
    }

    // Dois pets são iguais se tiverem o mesmo id
    //Ex, o pet tem dois donos, e os dois podem levar o pet em dias diferentes
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pet)) return false;
        return id == ((Pet) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Pet [" + id + "] " + nome + " (" + especie + ", " + raca + ")"
                + " - nasc. " + nascimento.format(f) + " - " + getIdade() + " ano(s)"
                + " - dono: " + cliente.getNome();
    }
}
