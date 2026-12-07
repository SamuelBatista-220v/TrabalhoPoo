
import CONTROLLER.*;
import REPOSITORY.*;
import SERVICE.ServicoPrestadoService;
import VISAO.cmd.*;

// faltou implementar a criaçao do codigo de forma automatica para nao precisar sempre conferir se ja existe ou nao
// e facil so usar um acrescetandor +1 no codigo ja existente
// mas vai ficar para a versao 3. provavelmente isso tera que implemntado de forma diferente para garantir a persistencia

public class Main {

    public static void main(String[] args) {

         //CAMADA REPOSITORY (persistência em ArrayList)

        ClienteRepository clienteRepository = new ClienteRepository();
        PetRepository petRepository = new PetRepository();
        ServicoRepository servicoRepository = new ServicoRepository();
        ServicoPrestadoRepository servicoPrestadoRepository = new ServicoPrestadoRepository();


          //CARREGAMENTO DOS DADOS INICIAIS (arquivos texto

        clienteRepository.carregarDados("dados/clientes.txt");
        servicoRepository.carregarDados("dados/servicos.txt");
        petRepository.carregarDados("dados/pets.txt", clienteRepository);
        servicoPrestadoRepository.carregarDados("dados/servicos_prestados.txt",
                petRepository, servicoRepository);


         // CAMADA SERVICE (regras de negócio, recebe o repository)

        ServicoPrestadoService servicoPrestadoService = new ServicoPrestadoService(servicoPrestadoRepository);


         // CAMADA CONTROLLER (recebe os services e repositorios)

        ClienteController clienteController = new ClienteController(clienteRepository);
        PetController petController = new PetController(petRepository, clienteRepository);
        ServicoController servicoController = new ServicoController(servicoRepository);
        ServicoPrestadoController servicoPrestadoController =
                new ServicoPrestadoController(servicoPrestadoService, petRepository, servicoRepository);



         //CAMADA DE VISÃO (recebe os controllers)

        UiCmdCliente uiCmdCliente = new UiCmdCliente(clienteController);
        UiCmdPet uiCmdPet = new UiCmdPet(petController, clienteController);
        UiCmdServico uiCmdServico = new UiCmdServico(servicoController);
        UiCmdServicoPrestado menuServicoPrestado =
                new UiCmdServicoPrestado(servicoPrestadoController, clienteController, petController, servicoController );


         //MENU PRINCIPAL
        UI_Cmd UICmd = new UI_Cmd(uiCmdCliente, uiCmdPet, uiCmdServico, menuServicoPrestado);
        UICmd.iniciar();
    }
}
