package MODEL;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Objects;


  //Registro de um serviço realizado em um pet.
  //Agregacaoo: Servico e Pet existem sem o ServicoPrestado,
  //mas o ServicoPrestado precisa dos dois.

public class ServicoPrestado {

    private int id;
    private Servico servico;
    private LocalDate data;
    private double valorCobrado;
    private Pet pet;

    public ServicoPrestado() {
    }

    public ServicoPrestado(int id, Pet pet, Servico servico,
                           double valorCobrado, LocalDate data) {
        this.id = id;
        this.pet = pet;
        this.servico = servico;
        this.valorCobrado = valorCobrado;
        this.data = data;
    }



    // Quantidade de dias entre a data do servioo e hoje.
    // Valor negativo indica um serviço agendado.

    public int getDiasDeExecucaoDoServico() {
        return (int) ChronoUnit.DAYS.between(data, LocalDate.now());
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }
    public Servico getServico() {
        return servico; }

    public void setData(LocalDate data)
    {
        this.data = data; }
    public LocalDate getData()
    {
        return data; }

    public void setValorCobrado(double valorCobrado) {
        this.valorCobrado = valorCobrado;
    }
    public double getValorCobrado() {
        return valorCobrado; }

    public void setPet(Pet pet) {
        this.pet = pet;
    }
    public Pet getPet() {
        return pet;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServicoPrestado)) return false;
        return id == ((ServicoPrestado) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("Atendimento [%d] %s em %s (%s) - R$ %.2f - há %d dia(s)",
                id, servico.getDescricao(), pet.getNome(),
                pet.getCliente().getNome(), valorCobrado, getDiasDeExecucaoDoServico())
                + " - " + data.format(f);
    }
}
