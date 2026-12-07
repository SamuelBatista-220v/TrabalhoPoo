package MODEL;


  //Serviço que depende de um profissional terceirizado.
  //alem do valor-base, tem o valor cobrado pelo profissional.

public class ServicoExterno extends Servico {

    private double valorTerceirizado;

    public ServicoExterno() {
    }

    public ServicoExterno(int id, String descricao, double valor, double valorTerceirizado) {
        super(id, descricao, valor);
        this.valorTerceirizado = valorTerceirizado;
    }

    // No serviço externo, o valor final
    //é calculado pelo valor-base + o valor do profissional,

    @Override
    public double valorFinalDoServico() {
        return getValor() + valorTerceirizado;
    }

    public double getValorTerceirizado() {
        return valorTerceirizado;
    }

    public void setValorTerceirizado(double valorTerceirizado) {
        this.valorTerceirizado = valorTerceirizado;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - Externo, terceirizado R$ %.2f", valorTerceirizado);
    }
}
