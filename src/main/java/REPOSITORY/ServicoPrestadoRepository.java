package REPOSITORY;

import MODEL.Cliente;
import MODEL.Pet;
import MODEL.Servico;
import MODEL.ServicoPrestado;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;



public class ServicoPrestadoRepository implements Repository<ServicoPrestado>{

    private ArrayList<ServicoPrestado> servicoPrestado;

    public ServicoPrestadoRepository() {
        servicoPrestado = new ArrayList<>();
    }

    public ArrayList<ServicoPrestado> listar() {
        return servicoPrestado;
    }

    public void adicionar(ServicoPrestado servicoPrestado) {
        this.servicoPrestado.add(servicoPrestado);
    }

    //emp 2
    // Troca o atendimento que tem esse id pelo novo. Devolve false se o id não existir.
    public boolean alterar(int id, ServicoPrestado novo) {
        for (int i = 0; i < servicoPrestado.size(); i++) {
            if (servicoPrestado.get(i).getId() == id) {
                servicoPrestado.set(i, novo);
                return true;
            }
        }
        return false;
    }

    public boolean remover(int id) {
        return servicoPrestado.removeIf(sp -> sp.getId() == id);
    }

    public ServicoPrestado buscarPorId(int id) {
        for (ServicoPrestado servicoPrestado : servicoPrestado) {
            if (servicoPrestado.getId() == id) return servicoPrestado;
        }
        return null;
    }


     //Retorna os servicos prestados entre as duas datas (inclusive).
    public ArrayList<ServicoPrestado> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        ArrayList<ServicoPrestado> resultado = new ArrayList<>();
        for (ServicoPrestado servicoPrestado : servicoPrestado) {
            if (!servicoPrestado.getData().isBefore(inicio) && !servicoPrestado.getData().isAfter(fim)) {
                resultado.add(servicoPrestado);
            }
        }
        return resultado;
    }

    // Retorna os pets atendidos pelo nome do dono
    public ArrayList<Pet> buscarBichosPorNomeDono(String nome) {
        ArrayList<Pet> resultado = new ArrayList<>();
        for (ServicoPrestado servicoPrestado : servicoPrestado) {
            Pet pet = servicoPrestado.getPet();
            if (pet.getCliente().getNome().toLowerCase().contains(nome.toLowerCase())
                    && !resultado.contains(pet)) {
                resultado.add(pet);
            }
        }
        return resultado;
    }


     //Retorna todos os servicos prestados aos pets de um cliente.
    public ArrayList<ServicoPrestado> buscarPorCliente(Cliente cliente) {
        ArrayList<ServicoPrestado> resultado = new ArrayList<>();
        for (ServicoPrestado servicoPrestado : servicoPrestado) {
            if (servicoPrestado.getPet().getCliente().equals(cliente)) {
                resultado.add(servicoPrestado);
            }
        }
        return resultado;
    }


     //Maior valor cobrado de um cliente em um único serviço (0 se não houver).
    public double maiorValorPorCliente(Cliente cliente) {
        double maior = 0;
        for (ServicoPrestado servicoPrestado : buscarPorCliente(cliente)) {
            if (servicoPrestado.getValorCobrado() > maior) {
                maior = servicoPrestado.getValorCobrado();
            }
        }
        return maior;
    }


     //Carrega atendimentos de um arquivo no formato:
     //id;idPet;idServico;valorCobrado;data(dd/MM/yyyy)

    public void carregarDados(String caminho, PetRepository petRepository,
                              ServicoRepository servicoRepository) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (String[] campos : LeitorArquivo.lerLinhas(caminho)) {
            try {
                Pet pet = petRepository.buscarPorId(Integer.parseInt(campos[1]));
                Servico servico = servicoRepository.buscarPorId(Integer.parseInt(campos[2]));
                if (pet == null || servico == null) {
                    System.out.println("Erro na linha (pet ou serviço inexistente): " + campos[0]);
                    continue;
                }
                adicionar(new ServicoPrestado(Integer.parseInt(campos[0]), pet, servico,
                        Double.parseDouble(campos[3]), LocalDate.parse(campos[4], f)));
            } catch (RuntimeException e) {
                System.out.println("Erro na linha de Atendimento: " + String.join(";", campos));
            }
        }
    }
}
