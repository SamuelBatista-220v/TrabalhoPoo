package REPOSITORY;

import MODEL.Cliente;

import java.util.ArrayList;


 //Persistencia dos clientes em memoria (ArrayList).

public class ClienteRepository {

    private ArrayList<Cliente> cliente;

    public ClienteRepository() {
        cliente = new ArrayList<>();

    }


    public void adicionar(Cliente cliente) {
        this.cliente.add(cliente);
    }
    //o this so e necessario no caso dos nomes serem iguais

    public ArrayList<Cliente> listar() {
        return cliente;
    }

    public Cliente buscarPorId(int id) {
        for (Cliente c : cliente) {
            if (c.getId() == id) return c;
        }
        return null;
    }






    public boolean remover(int id) {
        return cliente.removeIf(c -> c.getId() == id);
    }
    //forma normal, antiga e mais complicada.
    /*public boolean remover(int id) {
    for (int i = 0; i < clientes.size(); i++) {
        if (clientes.get(i).getId() == id) {
            clientes.remove(i);
            return true;
        }
    }
    return false;
    }*/


    //Carrega clientes no formato: id;nome;telefone
    public void carregarDados(String carregar) {
        for (String[] campo : LeitorArquivo.lerLinhas(carregar)) {
            try {
                adicionar(new Cliente(Integer.parseInt(campo[0]), campo[1], campo[2]));
            } catch (RuntimeException e) {
                System.out.println("erro na linha: " + String.join(";", campo));
            }
        }
    }
}
