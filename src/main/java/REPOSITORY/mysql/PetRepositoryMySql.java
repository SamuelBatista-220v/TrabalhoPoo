package REPOSITORY.mysql;

import MODEL.Cliente;
import MODEL.Especie;
import MODEL.Pet;
import REPOSITORY.Repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PetRepositoryMySql implements Repository<Pet> {

    public void adicionar(Pet pet) {
        String sql = """ 
                INSERT INTO pet
                (id, especie, raca , nascimento, id_cliente)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, pet.getId());
            comando.setString(2, pet.getNome());
            comando.setString(3, pet.getEspecie().name());
            comando.setString(4, pet.getRaca());
            comando.setDate(5, Date.valueOf(pet.getNascimento()));
            comando.setInt(6, pet.getCliente().getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir pet.", e);
        }

    }

    @Override
    public Pet buscarPorId(int id) {
        String sql = """
                SELECT p.id, p.nome, p.especie, p.raca, p.nascimento,
                       c.id AS c_id, c.nome AS c_nome, c.telefone AS c_telefone
                FROM pet p
                JOIN cliente c ON p.id_cliente = c.id
                WHERE p.id = ?
                """;
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            ResultSet r = comando.executeQuery();
            if (r.next()) {
                return montarPet(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pet.", e);
        }
        return null;
    }

    @Override
    public ArrayList<Pet> listar() {
        ArrayList<Pet> pets = new ArrayList<>();
        String sql = """
                SELECT p.id, p.nome, p.especie, p.raca, p.nascimento,
                       c.id AS c_id, c.nome AS c_nome, c.telefone AS c_telefone
                FROM pet p
                JOIN cliente c ON p.id_cliente = c.id
                """;
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql);
                ResultSet r = comando.executeQuery()
        ) {
            while (r.next()) {
                pets.add(montarPet(r));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pets.", e);
        }
        return pets;
    }

    @Override
    public boolean alterar(int id, Pet pet) {
        String sql = "UPDATE pet SET nome = ?, especie = ?, raca = ?, nascimento = ?, id_cliente = ? WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setString(1, pet.getNome());
            comando.setString(2, pet.getEspecie().name());
            comando.setString(3, pet.getRaca());
            comando.setDate(4, Date.valueOf(pet.getNascimento()));
            comando.setInt(5, pet.getCliente().getId());
            comando.setInt(6, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar pet.", e);
        }
    }

    @Override
    public boolean remover(int id) {
        String sql = "DELETE FROM pet WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover pet.", e);
        }
    }

    private Pet montarPet(ResultSet r) throws SQLException {
        Cliente dono = new Cliente(
                r.getInt("c_id"),
                r.getString("c_nome"),
                r.getString("c_telefone")
        );
        return new Pet(
                r.getInt("id"),
                r.getString("nome"),
                Especie.valueOf(r.getString("especie")),
                r.getString("raca"),
                r.getDate("nascimento").toLocalDate(),
                dono
        );
    }


}
