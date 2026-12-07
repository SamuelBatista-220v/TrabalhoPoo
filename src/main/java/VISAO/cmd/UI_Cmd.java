package VISAO.cmd;

//Menu principal da aplicação

public class UI_Cmd {

    private Teclado teclado;

    private UiCmdCliente uiCmdCliente;
    private UiCmdPet uiCmdPet;
    private UiCmdServico uiCmdServico;
    private UiCmdServicoPrestado menuServicoPrestado;

    public UI_Cmd(UiCmdCliente uiCmdCliente,
                  UiCmdPet uiCmdPet,
                  UiCmdServico uiCmdServico,
                  UiCmdServicoPrestado menuServicoPrestado) {
        this.teclado = new Teclado();
        this.uiCmdCliente = uiCmdCliente;
        this.uiCmdPet = uiCmdPet;
        this.uiCmdServico = uiCmdServico;
        this.menuServicoPrestado = menuServicoPrestado;
    }


    public void iniciar() {
        int opcao;
        do {
            System.out.println("""

        ╔══════════════════════════════╗
        ║          PETSHOP             ║
        ╠══════════════════════════════╣
        ║ 1 - Clientes                 ║
        ║ 2 - Pets                     ║
        ║ 3 - Serviços                 ║
        ║ 4 - Serviços Prestados       ║
        ║ 0 - Sair                     ║
        ╚══════════════════════════════╝""");
            opcao = teclado.lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> uiCmdCliente.iniciar();
                case 2 -> uiCmdPet.iniciar();
                case 3 -> uiCmdServico.iniciar();
                case 4 -> menuServicoPrestado.iniciar();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
