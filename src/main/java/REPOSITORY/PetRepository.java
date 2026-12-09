package REPOSITORY;

import MODEL.Cliente;
import MODEL.Especie;
import MODEL.Pet;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


 //Persistencia dos pets em memória (ArrayList).

public class PetRepository implements Repository<Pet> {

    private ArrayList<Pet> pet;


    public PetRepository() {
        pet = new ArrayList<>();
    }

    public boolean remover(int id) {
        return pet.removeIf(p -> p.getId() == id);
    }
    // usando ->

    public ArrayList<Pet> listar() {
        return pet;
    }

    //emp 3 (implementando por cuusa do contrato
    @Override
    public boolean alterar(int id, Pet novo) {
        for (int i = 0; i < pet.size(); i++) {
            if (pet.get(i).getId() == id) {
                pet.set(i, novo);
                return true;
            }
        }
        return false;
    }

    public void adicionar(Pet pet) {
        this.pet.add(pet);
    }

    public Pet buscarPorId(int id) {
        for (Pet pet : pet) {
            if (pet.getId() == id) return pet;
        }
        return null;
    }


      //Carrega pets de um arquivo no formato:
      //id;nome;especie;raca;nascimento(dd/MM/yyyy);idCliente
      //O cliente e buscado no ClienteRepository.

    public void carregarDados(String caminho, ClienteRepository clienteRepository) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (String[] campos : LeitorArquivo.lerLinhas(caminho)) {
            try {
                Cliente dono = clienteRepository.buscarPorId(Integer.parseInt(campos[5]));
                if (dono == null) {
                    System.out.println("Pet ignorado (cliente inexistente): " + campos[1]);
                    continue;
                }
                adicionar(new Pet(Integer.parseInt(campos[0]), campos[1], Especie.doTexto(campos[2]),
                        campos[3], LocalDate.parse(campos[4], f), dono));
            } catch (RuntimeException e) {
                System.out.println("Linha de pet ignorada: " + String.join(";", campos));
            }
        }
    }
}
