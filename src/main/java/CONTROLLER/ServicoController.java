package CONTROLLER;

import MODEL.Servico;
import MODEL.ServicoExterno;
import MODEL.ServicoInterno;
import REPOSITORY.Repository;
import REPOSITORY.ServicoRepository;

import java.util.ArrayList;


public class ServicoController {
private Repository<Servico> repository;

public ServicoController(Repository<Servico> repository) {
    this.repository = repository;
}



    //emp 3
/*
    private ServicoRepository repository;

    public ServicoController(ServicoRepository repository) {
        this.repository = repository;
    }

 */

    public boolean remover(int id) {
        return repository.remover(id);
    }


    //imp 2
    //com CRMV (responsável) é um serviço interno, sem CRMV é um serviço externo.
    public void adicionar(int id, String descricao, double valor,
                          String responsavel, double valorTerceirizado) {
        Servico servico;
        if (responsavel == null || responsavel.isBlank()) {
            servico = new ServicoExterno(id, descricao, valor, valorTerceirizado);
        } else {
            servico = new ServicoInterno(id, descricao, valor, responsavel);
        }
        repository.adicionar(servico);
    }

    public ArrayList<Servico> listar() {
        return repository.listar();
    }

    public Servico buscar(int id) {
        return repository.buscarPorId(id);
    }
}
