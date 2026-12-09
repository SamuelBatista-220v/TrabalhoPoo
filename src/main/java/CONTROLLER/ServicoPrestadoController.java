package CONTROLLER;

import MODEL.Cliente;
import MODEL.Pet;
import MODEL.Servico;
import MODEL.ServicoPrestado;
import REPOSITORY.PetRepository;
import REPOSITORY.Repository;
import REPOSITORY.ServicoRepository;
import SERVICE.ServicoPrestadoService;

import java.time.LocalDate;
import java.util.ArrayList;


public class ServicoPrestadoController {

    private ServicoPrestadoService service;
    private Repository<Pet> repositoryPet;
    private Repository<Servico> repositoryServico;

    public ServicoPrestadoController(ServicoPrestadoService service, Repository<Pet> repositoryPet, Repository<Servico> repositoryServico) {
        this.service = service;
        this.repositoryPet = repositoryPet;
        this.repositoryServico = repositoryServico;
    }


    //emp 3
/*
    private ServicoPrestadoService service;
    private PetRepository repositoryPet;
    private ServicoRepository repositoryServico;

    public ServicoPrestadoController(ServicoPrestadoService service,
                                     PetRepository repositoryPet,
                                     ServicoRepository repositoryServico) {
        this.service = service;
        this.repositoryPet = repositoryPet;
        this.repositoryServico = repositoryServico;
    }

 */

    public double maiorValorPorCliente(Cliente cliente) {
        return service.maiorValorPorCliente(cliente);
    }

    public boolean removerServicoPrestado(int id) {
        return service.remover(id);
    }

    // Troca o atendimento de código "id" por um novo. Devolve false se o código não existir.
    public boolean alterar (int id, ServicoPrestado novo) {
        return service.alterar(id, novo);
    }
    //pelo visto o alterar esta sem uso, tirar a duvida dps

    public ServicoPrestado buscar(int id) {
        return service.buscar(id);
    }

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        return service.buscarBichosPorNomeDono(nome);
    }

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        return service.buscarPorPeriodo(inicio, fim);
    }

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        return service.buscarPorCliente(cliente);
    }


    // Se uma regra de negócio for violada, o Service lança IllegalArgumentException. nao aqui em outro lugar e claro, o erro e pego la UiCmdServicoPrestado.java. Captura e mostra a mensagem
    public boolean adicionar(int id, int idPet, int idServico, double valorCobrado, LocalDate data) {
        Pet pet = repositoryPet.buscarPorId(idPet);
        Servico servico = repositoryServico.buscarPorId(idServico);
        if (pet == null || servico == null) {
            return false;
        }
        service.adicionar(new ServicoPrestado(id, pet, servico, valorCobrado, data));
        return true;
    }


    public ArrayList<ServicoPrestado> listar() {
        return service.listar();
    }
}
