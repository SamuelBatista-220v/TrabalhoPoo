package VISAO.cmd;

import CONTROLLER.ClienteController;
import MODEL.Cliente;


public class UiCmdCliente {

    private Teclado teclado;
    private ClienteController controller;

    public UiCmdCliente(ClienteController controller) {
        this.teclado = new Teclado();
        this.controller = controller;
    }


    public void iniciar() {
        int opcao;
        do {
            System.out.println("""
        ╔══════════════════════════════╗
        ║           CLIENTES           ║
        ╠══════════════════════════════╣
        ║ 1 - Listar                   ║
        ║ 2 - Buscar                   ║
        ║ 3 - Alterar                  ║
        ║ 4 - Apagar                   ║
        ║ 0 - Voltar                   ║
        ╚══════════════════════════════╝""");
            opcao = teclado.lerInt("Escolha uma opção: "); //chama o lerInt auxiliar do teclado, muito util para evitar erros
            switch (opcao) {
                case 1 -> listar();
                case 2 -> buscar();
                case 3 -> alterar();
                case 4 -> apagar();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void listar() {
        if (controller.listar().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        }
        for (Cliente cliente : controller.listar()) {
            System.out.println(cliente);
        }
    }

    private void buscar() {
        Cliente cliente = controller.buscar(teclado.lerInt("Código do cliente: "));
        System.out.println(cliente != null ? cliente : "Cliente não encontrado.");
    }

    private void alterar() {
        Cliente cliente = controller.buscar(teclado.lerInt("Código do cliente: "));
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.println("Atual: " + cliente);
        cliente.setNome(teclado.lerTexto("Novo nome: "));
        cliente.setTelefone(teclado.lerTelefone("Novo telefone (dd) ddddd-dddd: "));
        System.out.println("Cliente alterado.");
    }

    private void apagar() {
        boolean apagou = controller.remover(teclado.lerInt("Código do cliente: "));
        System.out.println(apagou ? "Cliente removido." : "Cliente não encontrado.");
    }
}
