package SERVICE;

import MODEL.Cliente;
import MODEL.Pet;
import MODEL.ServicoPrestado;
import REPOSITORY.ServicoPrestadoRepository;

import java.time.LocalDate;
import java.util.ArrayList;

//imp 2
 // Camada de serviço: guarda as regras de negocio .
 // O controller chama o service, e o service é quem fala com o repository.
 //  Assim o repository só guarda/busca dados e nao decide o que é permitido. (seguindo a ideia do MVC)

public class ServicoPrestadoService {

    private ServicoPrestadoRepository repository;

    public ServicoPrestadoService(ServicoPrestadoRepository repository) {
        this.repository = repository;
    }


     //Regras para registrar um atendimento:
     // 1) o valor cobrado não pode ser negativo; do pdf
     // 2) a data não pode ser uma data do passado. do pdf
     // Se alguma regra for violada, lança IllegalArgumentException com a mensagem de erro.

    public void adicionar(ServicoPrestado servicoPrestado) {
        validar(servicoPrestado);
        repository.adicionar(servicoPrestado);
    }


    public boolean alterar(int id, ServicoPrestado novo) {
        validar(novo);
        return repository.alterar(id, novo);
    }

    private void validar(ServicoPrestado servicoPrestado) {
        if (servicoPrestado.getValorCobrado() < 0) {
            throw new IllegalArgumentException("O valor cobrado nao pode ser negativo.");
        }
        if (servicoPrestado.getData().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data do servico nao pode ser anterior a hoje.");
        }
    }

    public double maiorValorPorCliente(Cliente cliente) {
        return repository.maiorValorPorCliente(cliente);
    }

    public boolean remover(int id) {
        return repository.remover(id);
    }

    public ServicoPrestado buscar(int id) {
        return repository.buscarPorId(id);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return repository.buscarBichosPorNomeDono(nome);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return repository.buscarPorPeriodo(inicio, fim);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return repository.buscarPorCliente(cliente);
    }

    public ArrayList<ServicoPrestado> listar() {
        return repository.listar();
    }
}
