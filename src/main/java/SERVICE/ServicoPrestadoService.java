package SERVICE;

import MODEL.Cliente;
import MODEL.Pet;
import MODEL.ServicoPrestado;
import REPOSITORY.ServicoPrestadoRepository;
import REPOSITORY.Repository;

import java.time.LocalDate;
import java.util.ArrayList;

//imp 2
 // Camada de serviço: guarda as regras de negocio .
 // O controller chama o service, e o service é quem fala com o repository.
 //  Assim o repository só guarda/busca dados e nao decide o que é permitido. (seguindo a ideia do MVC)


//emp 3
// Trocar ServicoPrestadoRepository por Repository<ServicoPrestado>
//(no import, no atributo private e no parâmetro do construtor).
//Desacoplar o Service do ArrayList. Assim, ele passa a aceitar qualquer classe que assine o contrato Repository<ServicoPrestado> —
// tanto o repositório em memória quanto o novo do MariaDB, sem precisar alterar o Service depois.
//

// Colocar os laços for das 4 buscas (buscarPorPeriodo, buscarBichosPorNomeDono,
// buscarPorCliente e maiorValorPorCliente) dentro do Service, percorrendo repository.listar().

public class ServicoPrestadoService {

    //private ServicoPrestadoRepository repository;
    private Repository<ServicoPrestado> repository;

    //public ServicoPrestadoService(ServicoPrestadoRepository repository) {
    //    this.repository = repository;
    //}

    public ServicoPrestadoService(Repository<ServicoPrestado> repository) {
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

    //emp 3 (alterando aqui para usar diretmaente no msql ao inves de usar o array do servicoPrestadoRepository
    //public double maiorValorPorCliente(Cliente cliente) {
    //    return repository.maiorValorPorCliente(cliente);
    //}

    public double maiorValorPorCliente(Cliente cliente) {
        double maior = 0;
        for (ServicoPrestado sp : buscarPorCliente(cliente)) {
            if (sp.getValorCobrado() > maior) {
                maior = sp.getValorCobrado();
            }
        }
        return maior;
    }



    public boolean remover(int id) {
        return repository.remover(id);
    }

    public ServicoPrestado buscar(int id) {
        return repository.buscarPorId(id);
    }

    //emp 3 (mesmo motivo)
    //public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
    //    return repository.buscarBichosPorNomeDono(nome);
    //}

    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        ArrayList<Pet> resultado = new ArrayList<>();
        for (ServicoPrestado sp : repository.listar()) {
            Pet pet = sp.getPet();
            if (pet.getCliente().getNome().toLowerCase().contains(nome.toLowerCase())
                    && !resultado.contains(pet)) {
                resultado.add(pet);
            }
        }
        return resultado;
    }


    // emp 3 (mesma coisa)
    //public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
    //    return repository.buscarPorPeriodo(inicio, fim);
    //}

    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        ArrayList<ServicoPrestado> resultado = new ArrayList<>();
        for (ServicoPrestado sp : repository.listar()) {
            if (!sp.getData().isBefore(inicio) && !sp.getData().isAfter(fim)) {
                resultado.add(sp);
            }
        }
        return resultado;
    }

    //emp 3 (mesmo motivo)
    //public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
    //    return repository.buscarPorCliente(cliente);
    //}

    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        ArrayList<ServicoPrestado> resultado = new ArrayList<>();
        for (ServicoPrestado sp : repository.listar()) {
            if (sp.getPet().getCliente().equals(cliente)) {
                resultado.add(sp);
            }
        }
        return resultado;
    }



    public ArrayList<ServicoPrestado> listar() {
        return repository.listar();
    }
}
