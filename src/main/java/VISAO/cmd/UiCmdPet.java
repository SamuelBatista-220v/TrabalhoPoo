package VISAO.cmd;

import CONTROLLER.ClienteController;
import CONTROLLER.PetController;
import MODEL.Cliente;
import MODEL.Especie;
import MODEL.Pet;


public class UiCmdPet {

    private Teclado teclado;
    private PetController controller;
    private ClienteController controllerCliente;

    public UiCmdPet(PetController controller, ClienteController controllerCliente) {
        this.teclado = new Teclado();
        this.controller = controller;
        this.controllerCliente = controllerCliente;
    }


    public void iniciar() {
        int opcao;
        do {
            System.out.println("""
        ╔══════════════════════════════╗
        ║             PETS             ║
        ╠══════════════════════════════╣
        ║ 1 - Adicionar                ║
        ║ 2 - Listar                   ║
        ║ 3 - Alterar                  ║
        ║ 4 - Buscar                   ║
        ║ 5 - Apagar                   ║
        ║ 0 - Voltar                   ║
        ╚══════════════════════════════╝""");
            opcao = teclado.lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> adicionar();
                case 2 -> listar();
                case 3 -> alterar();
                case 4 -> buscar();
                case 5 -> apagar();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }


    private void adicionar() {
        int id = teclado.lerInt("Código do pet: ");
        if (controller.buscar(id) != null) {
            System.out.println("Já existe um pet com esse código.");
            return;
        }

        int idCliente = teclado.lerInt("Código do cliente (dono): ");
        Cliente dono = controllerCliente.buscar(idCliente);
        if (dono == null) {
            System.out.println("Cliente não encontrado. Vamos cadastrá-lo.");
            String nomeCliente = teclado.lerTexto("Nome do cliente: ");
            String telefone = teclado.lerTelefone("Telefone (dd) ddddd-dddd: ");
            controllerCliente.adicionar(idCliente, nomeCliente, telefone);
        } else {
            System.out.println("Dono: " + dono.getNome());
        }

        String nome = teclado.lerTexto("Nome do pet: ");
        Especie especie = teclado.lerEspecie("Espécie (escolha o numero): ");
        String raca = teclado.lerTexto("Raça: ");
        var nascimento = teclado.lerData("Data de nascimento (dd/MM/yyyy): ");

        controller.adicionar(id, nome, especie, raca, nascimento, idCliente);
        System.out.println("Pet cadastrado com sucesso!");
    }

    private void listar() {
        if (controller.listar().isEmpty()) {
            System.out.println("Nenhum pet cadastrado.");
        }
        for (Pet pet : controller.listar()) {
            System.out.println(pet);
        }
    }

    private void buscar() {
        Pet pet = controller.buscar(teclado.lerInt("Código do pet: "));
        System.out.println(pet != null ? pet : "Pet não encontrado.");
    }

    private void alterar() {
        Pet pet = controller.buscar(teclado.lerInt("Codigo do pet: "));
        if (pet == null) {
            System.out.println("Pet nao encontrado.");
            return;
        }
        System.out.println("Atual: " + pet);
        pet.setNome(teclado.lerTexto("Novo nome: "));
        pet.setEspecie(teclado.lerEspecie("Nova espécie (escolha o numero): "));
        pet.setRaca(teclado.lerTexto("Nova raça: "));
        pet.setNascimento(teclado.lerData("Nova data de nascimento (dd/MM/yyyy): "));
        System.out.println("Pet alterado.");
    }

    private void apagar() {
        boolean apagou = controller.remover(teclado.lerInt("Código do pet: "));
        System.out.println(apagou ? "Pet removido." : "Pet não encontrado.");
    }
}
