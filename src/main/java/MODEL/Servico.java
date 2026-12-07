package MODEL;

import java.util.Objects;

//imp 2 mudou um monte de coisa começando pelo abstract

public abstract class Servico {
    //servico agora como abstrato
    // o abstrate obriga que so sejam feitos o ServicoInterno ou ServicoExterno e nao mais new Servico(...)

    private int id;
    private String descricao;
    private double valor; // valor-base do serviço

    public Servico() {
    }

    public Servico(int id, String descricao, double valor) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
    }


    //Valor final cobrado pelo serviço.
     //Cada classe  (Interno e Externo) implementa o se propriou calculo .

    public abstract double valorFinalDoServico();

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    // Dois serviços so sao iguais se tiverem o mesmo id (equals)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Servico)) return false;
        return id == ((Servico) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Servico [%d] %s - valor base R$ %.2f - valor final R$ %.2f",
                id, descricao, valor, valorFinalDoServico());
    }
}
