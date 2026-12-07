package MODEL;


  //Serviço realizado pela própria equipe do petshop.
  //Guarda o CRMV (Conselho Regional de Medicina Veterinária)
  //da pessoa responsável pelo procedimento.

public class ServicoInterno extends Servico {

    private String crmv;

    public ServicoInterno() {
    }

    public ServicoInterno(int id, String descricao, double valor, String crmv) {
        super(id, descricao, valor);
        this.crmv = crmv;
    }


    @Override
    public double valorFinalDoServico() {
        return getValor();
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }

    @Override
    public String toString() {
        return super.toString() + "  Interno, CRMV: " + crmv;
    }
}
