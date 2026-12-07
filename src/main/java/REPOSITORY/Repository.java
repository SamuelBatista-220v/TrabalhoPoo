package REPOSITORY;

import java.util.ArrayList;

public interface Repository<T> {  //O <T> funciona como um "espaço reservado" para o tipo: quando uma classe fizer implements Repository<Cliente> todo T vira automaticamente Cliente.;

    void adicionar(T objeto);

    T buscarPorId(int id);

    ArrayList<T> listar();

    boolean alterar(int id, T objeto);

    boolean remover(int id);
}