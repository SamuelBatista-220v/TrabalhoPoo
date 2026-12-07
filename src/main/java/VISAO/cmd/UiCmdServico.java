package VISAO.cmd;

import CONTROLLER.ServicoController;
import MODEL.Servico;
import MODEL.ServicoExterno;
import MODEL.ServicoInterno;


public class UiCmdServico {

    private Teclado teclado;
    private ServicoController controller;

    public UiCmdServico(ServicoController controller) {
        this.teclado = new Teclado();
        this.controller = controller;
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("""
        ╔══════════════════════════════╗
        ║           SERVIÇOS           ║
        ╠══════════════════════════════╣
        ║ 1 - Adicionar                ║
        ║ 2 - Listar                   ║
        ║ 3 - Buscar                   ║
        ║ 4 - Apagar                   ║
        ║ 5 - Alterar                  ║
        ║ 0 - Voltar                   ║
        ╚══════════════════════════════╝""");
            opcao = teclado.lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> adicionar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> apagar();
                case 5 -> alterar();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void adicionar() {
        int id = teclado.lerInt("Código do serviço: ");
        if (controller.buscar(id) != null) {
            System.out.println("Já existe um serviço com esse código.");
            return;
        }
        String descricao = teclado.lerTexto("Descrição: ");
        double valor = teclado.lerDouble("Valor base (R$): ");

        //imp 2
        // o serviço interno guarda o CRMV, o externo guarda o valor do terceirizado
        int tipo = lerTipo();
        String responsavel = null;
        double valorTerceirizado = 0;
        if (tipo == 1) {
            responsavel = lerCrmv();
        } else {
            valorTerceirizado = teclado.lerDouble("Valor do serviço terceirizado (R$): ");
        }

        controller.adicionar(id, descricao, valor, responsavel, valorTerceirizado);
        System.out.println("Serviço cadastrado!");
    }

    private void listar() {

        if (controller.listar().isEmpty()) {
            System.out.println("Nenhum serviço cadastrado.");
        }
        for (Servico servico : controller.listar()) {
            System.out.println(servico);
        }
    }

    private void buscar() {
        Servico servico = controller.buscar(teclado.lerInt("Código do serviço: "));
        System.out.println(servico != null ? servico : "Serviço não encontrado.");
    }


    private void apagar() {
        boolean apagou = controller.remover(teclado.lerInt("Código do serviço: "));
        System.out.println(apagou ? "Serviço removido." : "Serviço não encontrado.");
    }

    private void alterar() {
        Servico servico = controller.buscar(teclado.lerInt("Código do serviço: "));
        if (servico == null) {
            System.out.println("Serviço não encontrado.");
            return;
        }
        System.out.println("Atual: " + servico);
        servico.setDescricao(teclado.lerTexto("Nova descrição: "));
        servico.setValor(teclado.lerDouble("Novo valor base (R$): "));

        //imp 2
        // cada tipo tem um dado extra: CRMV (interno) ou valor do terceirizado (externo)
        if (servico instanceof ServicoInterno) {
            ((ServicoInterno) servico).setCrmv(lerCrmv());
        } else if (servico instanceof ServicoExterno) {
            ((ServicoExterno) servico).setValorTerceirizado(
                    teclado.lerDouble("Novo valor do terceirizado (R$): "));
        }
        System.out.println("Serviço alterado.");
    }

    //imp 2
    // Pergunta o tipo do serviço e repete até o usuário digitar 1 ou 2
    private int lerTipo() { //repete a pergunta até a pessoa digitar 1 ou 2
        int tipo = teclado.lerInt("Qual o tipo do serviço: 1) Interno ou 2) Externo: ");
        while (tipo != 1 && tipo != 2) {
            System.out.println("Opção inválida.");
            tipo = teclado.lerInt("Qual o tipo do serviço: 1) Interno ou 2) Externo: ");
        }
        return tipo;
    }

    // O CRMV é obrigatorio no serviço interno. Se ficasse vazio, o controller
    // entenderia que o serviço e externo.
    private String lerCrmv() { //lerCrmv() exige que não fique vazio
        String crmv = teclado.lerTexto("CRMV do responsável pelo serviço: ");
        while (crmv.isBlank()) {
            System.out.println("O CRMV não pode ficar vazio.");
            crmv = teclado.lerTexto("CRMV do responsável pelo serviço: ");
        }
        return crmv;
    }

}

