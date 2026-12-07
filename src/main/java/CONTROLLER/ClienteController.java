package CONTROLLER;

import MODEL.Cliente;
import REPOSITORY.ClienteRepository;

import java.util.ArrayList;


public class ClienteController {

    private ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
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
