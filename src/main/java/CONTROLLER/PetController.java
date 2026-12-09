package CONTROLLER;

import MODEL.Cliente;
import MODEL.Especie;
import MODEL.Pet;
import REPOSITORY.ClienteRepository;
import REPOSITORY.PetRepository;
import REPOSITORY.Repository;

import java.time.LocalDate;
import java.util.ArrayList;


public class PetController {
    private Repository<Pet> repository;
    private Repository<Cliente> repositoryCliente;

    public PetController(Repository<Pet> repository, Repository<Cliente> repositoryCliente) {
        this.repository = repository;
        this.repositoryCliente = repositoryCliente;
    }


    //emp 3
    /*
    private PetRepository repository;
    private ClienteRepository repositoryCliente;

    public PetController(PetRepository repository, ClienteRepository repositoryCliente) {
        this.repository = repository;
        this.repositoryCliente = repositoryCliente;
    }
*/
    public Pet buscar(int id) {
        return repository.buscarPorId(id);
    }

    public ArrayList<Pet> listar() {
        return repository.listar();
    }

    public boolean remover(int id) {
        return repository.remover(id);
    }


    //Cadastra um pet associando o ao cliente
    public void adicionar(int id, String nome, Especie especie, String raca,
                          LocalDate nascimento, int idCliente) {
        Cliente dono = repositoryCliente.buscarPorId(idCliente);
        if (dono == null) {
            throw new IllegalArgumentException("Cliente " + idCliente + " não encontrado.");
        }
        //trhow new da erro e chama o catch na funçao auxiliar do teclado
        repository.adicionar(new Pet(id, nome, especie, raca, nascimento, dono));
    }
}
