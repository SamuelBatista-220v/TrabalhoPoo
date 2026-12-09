package REPOSITORY;

import MODEL.Servico;
import MODEL.ServicoExterno;
import MODEL.ServicoInterno;

import java.util.ArrayList;


public class ServicoRepository implements Repository<Servico> {

    private ArrayList<Servico> servico;

    public ServicoRepository() {
        servico = new ArrayList<>();
    }

    public Servico buscarPorId(int id) {
        for (Servico servico : servico) {
            if (servico.getId() == id) return servico;
        }
        return null;
    }

    public ArrayList<Servico> listar() {
        return servico;
    }

    //emp 3 ( finalizando o contrato implements
    @Override
    public boolean alterar(int id, Servico novo) {
        for (int i = 0; i < servico.size(); i++) {
            if (servico.get(i).getId() == id) {
                servico.set(i, novo);
                return true;
            }
        }
        return false;
    }

    public void adicionar(Servico servico) {
        this.servico.add(servico);
    }

    public boolean remover(int id) {
        return servico.removeIf(s -> s.getId() == id);
    }


    //imp 2
    // Carrega servicos no formato: id;descricao;valor;tipo;extra
    // tipo INTERNO -> extra é o CRMV | tipo EXTERNO -> extra é o valor do terceirizado
    public void carregarDados(String carregar) {
        for (String[] campos : LeitorArquivo.lerLinhas(carregar)) {
            //imp2
            try {
                int id = Integer.parseInt(campos[0]);
                double valor = Double.parseDouble(campos[2]);
                String tipo = campos[3].trim().toUpperCase();
                if (tipo.equals("INTERNO")) {
                    adicionar(new ServicoInterno(id, campos[1], valor, campos[4]));
                } else if (tipo.equals("EXTERNO")) {
                    adicionar(new ServicoExterno(id, campos[1], valor, Double.parseDouble(campos[4])));
                } else {
                    throw new IllegalArgumentException("tipo de servico invalido: " + tipo);
                }
                //imp2
            } catch (RuntimeException e) {
                System.out.println("Erro na linha de servico: " + String.join(";", campos));
            }
        }
    }
}
