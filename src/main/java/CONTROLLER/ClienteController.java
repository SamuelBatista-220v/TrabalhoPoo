package CONTROLLER;

import MODEL.Cliente;
import REPOSITORY.ClienteRepository;
import REPOSITORY.Repository;

import java.util.ArrayList;


//emp 3 (agora usando Com Repository<Cliente> (desacoplado): para desaclopar)
public class ClienteController {

    private Repository<Cliente> repository;

    public ClienteController(Repository<Cliente> repository) {
        this.repository = repository;
    }

    public Cliente buscar(int id) {
        return repository.buscarPorId(id);
    }

    public ArrayList<Cliente> listar() {
        return repository.listar();
    }

    public boolean remover(int id) {
        return repository.remover(id);
    }

    public void adicionar(int id, String nome, String telefone) {
        repository.adicionar(new Cliente(id, nome, telefone));
    }
}
