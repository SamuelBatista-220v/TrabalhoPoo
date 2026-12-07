package VISAO.cmd;

import CONTROLLER.ClienteController;
import CONTROLLER.PetController;
import CONTROLLER.ServicoController;
import CONTROLLER.ServicoPrestadoController;
import MODEL.Cliente;
import MODEL.Pet;
import MODEL.Servico;
import MODEL.ServicoPrestado;

import java.time.LocalDate;
import java.util.ArrayList;


public class UiCmdServicoPrestado {

    private Teclado teclado;
    private ServicoPrestadoController controller;
    private ClienteController controllerCliente;
    private PetController controllerPet;    //extra para buscar pet pelo id, nao esta no diagrama mas e util
    private ServicoController controllerServico;

    public UiCmdServicoPrestado(ServicoPrestadoController controller,
                                ClienteController controllerCliente,
                                PetController controllerPet,
                                ServicoController controllerServico) {
        this.teclado = new Teclado();
        this.controller = controller;
        this.controllerCliente = controllerCliente;
        this.controllerPet = controllerPet;
        this.controllerServico = controllerServico;
    }


    //menu
    public void iniciar() {
        int opcao;
        do {System.out.println("""
        ╔═════════════════════════════════════╗
        ║          SERVIÇOS PRESTADOS         ║
        ╠═════════════════════════════════════╣
        ║ 1 - Registrar serviço prestado      ║
        ║ 2 - Listar                          ║
        ║ 3 - Buscar                          ║
        ║ 4 - Apagar                          ║
        ║ 5 - Serviços por período            ║
        ║ 6 - Serviços de um cliente          ║
        ║ 7 - Animais pelo nome do dono       ║
        ║ 8 - Maior valor pago por um cliente ║
        ║ 0 - Voltar                          ║
        ╚═════════════════════════════════════╝""");
            opcao = teclado.lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> adicionar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> apagar();
                case 5 -> servicosPorPeriodo();
                case 6 -> servicosDoCliente();
                case 7 -> animaisDoDono();
                case 8 -> maiorValor();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }


     //Registra um atendimento.e mostra o valor do serviço

    private void adicionar() {
        int id = teclado.lerInt("Código do atendimento: ");
        if (controller.buscar(id) != null) {
            System.out.println("Já existe um atendimento com esse código.");
            return;
        }

        int idPet = teclado.lerInt("Código do pet: ");
        Pet pet = controllerPet.buscar(idPet);
        if (pet == null) {
            System.out.println("Pet não encontrado.");
            return;
        }
        System.out.println("Pet: " + pet.getNome() + " (dono: " + pet.getCliente().getNome() + ")");

        int idServico = teclado.lerInt("Código do serviço: ");
        Servico servico = controllerServico.buscar(idServico);
        if (servico == null) {
            System.out.println("Serviço nao encontrado.");
            return;
        }
        // Regra: mostrar serviço e valor antes de digitar o valor cobrado
        // (valorFinalDoServico: cada tipo de serviço calcula o seu valor)
        System.out.printf("Serviço escolhido: %s - valor de tabela R$ %.2f%n",
                servico.getDescricao(), servico.valorFinalDoServico());

        double valorCobrado = teclado.lerDouble("Valor cobrado (R$): ");
        LocalDate data = teclado.lerData("Data do serviço (dd/MM/yyyy): ");

        // o service rejeita o atendimento se o (valor for negativo, data for passada)
        try {
            if (controller.adicionar(id, idPet, idServico, valorCobrado, data)) {
                System.out.println("Serviço prestado registrado!");
            } else {
                System.out.println("Pet ou serviço não encontrado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Não foi possível registrar: " + e.getMessage());
        }
    }

    private void listar() {
        imprimir(controller.listar());
    }




    private void buscar() {
        ServicoPrestado servicoPrestado = controller.buscar(teclado.lerInt("Código do atendimento: "));
        System.out.println(servicoPrestado != null ? servicoPrestado : "Atendimento não encontrado.");
    }

    private void apagar() {
        boolean apagou = controller.removerServicoPrestado(teclado.lerInt("Codigo do atendimento: "));
        System.out.println(apagou ? "Atendimento removido." : "Atendimento não encontrado.");
    }

    private void servicosPorPeriodo() {
        LocalDate inicio = teclado.lerData("Data inicial (dd/MM/yyyy): ");
        LocalDate fim = teclado.lerData("Data final (dd/MM/yyyy): ");
        imprimir(controller.buscarPorPeriodo(inicio, fim));
    }

    private void servicosDoCliente() {
        Cliente cliente = lerCliente();
        if (cliente != null) {
            imprimir(controller.buscarPorCliente(cliente));
        }
    }

    // do dono (logo buscar pelo nome do dono) la do controller
    private void animaisDoDono() {
        ArrayList<Pet> pets = controller.buscarBichosPorNomeDono(teclado.lerTexto("Nome do dono: "));
        if (pets.isEmpty()) {
            System.out.println("Nenhum animal encontrado.");
        }
        for (Pet pet : pets) {
            System.out.println(pet);
        }
    }

    private void maiorValor() {
        Cliente cliente = lerCliente();
        if (cliente != null) {
            System.out.printf("Maior valor pago por %s: R$ %.2f%n",
                    cliente.getNome(), controller.maiorValorPorCliente(cliente));
        }
    }

    private Cliente lerCliente() {
        Cliente cliente = controllerCliente.buscar(teclado.lerInt("Código do cliente: "));
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
        }
        return cliente;
    }


    //metodo auxiliar que ajuda na hora de imprimir , com isso nao preciso repetir a mesma
    //coisa nas funçoes que usam listar
    private void imprimir(ArrayList<ServicoPrestado> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum atendimento encontrado.");
        }
        for (ServicoPrestado servicoPrestado : lista) {
            System.out.println(servicoPrestado);
        }
    }
}
