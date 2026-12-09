package REPOSITORY.mysql;

import MODEL.Cliente;
import MODEL.Especie;
import MODEL.Pet;
import MODEL.Servico;
import MODEL.ServicoExterno;
import MODEL.ServicoInterno;
import MODEL.ServicoPrestado;
import REPOSITORY.Repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServicoPrestadoRepositoryMySql implements Repository<ServicoPrestado> {

    @Override
    public void adicionar(ServicoPrestado sp) {
        String sql = "INSERT INTO servico_prestado (id, id_pet, id_servico, valor_cobrado, data) VALUES (?, ?, ?, ?, ?)";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, sp.getId());
            comando.setInt(2, sp.getPet().getId());
            comando.setInt(3, sp.getServico().getId());
            comando.setDouble(4, sp.getValorCobrado());
            comando.setDate(5, Date.valueOf(sp.getData()));
            comando.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir serviço prestado.", e);
        }
    }

    @Override
    public ServicoPrestado buscarPorId(int id) {
        String sql = """
                SELECT sp.id, sp.valor_cobrado, sp.data,
                       p.id AS p_id, p.nome AS p_nome, p.especie AS p_especie, p.raca AS p_raca, p.nascimento AS p_nasc,
                       c.id AS c_id, c.nome AS c_nome, c.telefone AS c_tel,
                       s.id AS s_id, s.descricao AS s_desc, s.valor AS s_valor, s.tipo AS s_tipo,
                       s.responsavel AS s_resp, s.valor_terceirizado AS s_terc
                FROM servico_prestado sp
                JOIN pet p ON sp.id_pet = p.id
                JOIN cliente c ON p.id_cliente = c.id
                JOIN servico s ON sp.id_servico = s.id
                WHERE sp.id = ?
                """;
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            ResultSet r = comando.executeQuery();
            if (r.next()) {
                return montarServicoPrestado(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar serviço prestado.", e);
        }
        return null;
    }

    @Override
    public ArrayList<ServicoPrestado> listar() {
        ArrayList<ServicoPrestado> lista = new ArrayList<>();
        String sql = """
                SELECT sp.id, sp.valor_cobrado, sp.data,
                       p.id AS p_id, p.nome AS p_nome, p.especie AS p_especie, p.raca AS p_raca, p.nascimento AS p_nasc,
                       c.id AS c_id, c.nome AS c_nome, c.telefone AS c_tel,
                       s.id AS s_id, s.descricao AS s_desc, s.valor AS s_valor, s.tipo AS s_tipo,
                       s.responsavel AS s_resp, s.valor_terceirizado AS s_terc
                FROM servico_prestado sp
                JOIN pet p ON sp.id_pet = p.id
                JOIN cliente c ON p.id_cliente = c.id
                JOIN servico s ON sp.id_servico = s.id
                """;
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql);
                ResultSet r = comando.executeQuery()
        ) {
            while (r.next()) {
                lista.add(montarServicoPrestado(r));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar serviços prestados.", e);
        }
        return lista;
    }

    @Override
    public boolean alterar(int id, ServicoPrestado sp) {
        String sql = "UPDATE servico_prestado SET id_pet = ?, id_servico = ?, valor_cobrado = ?, data = ? WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, sp.getPet().getId());
            comando.setInt(2, sp.getServico().getId());
            comando.setDouble(3, sp.getValorCobrado());
            comando.setDate(4, Date.valueOf(sp.getData()));
            comando.setInt(5, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar serviço prestado.", e);
        }
    }

    @Override
    public boolean remover(int id) {
        String sql = "DELETE FROM servico_prestado WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover serviço prestado.", e);
        }
    }

    private ServicoPrestado montarServicoPrestado(ResultSet r) throws SQLException {
        Cliente dono = new Cliente(r.getInt("c_id"), r.getString("c_nome"), r.getString("c_tel"));
        Pet pet = new Pet(
                r.getInt("p_id"),
                r.getString("p_nome"),
                Especie.valueOf(r.getString("p_especie")),
                r.getString("p_raca"),
                r.getDate("p_nasc").toLocalDate(),
                dono
        );

        Servico servico;
        if ("INTERNO".equalsIgnoreCase(r.getString("s_tipo"))) {
            servico = new ServicoInterno(r.getInt("s_id"), r.getString("s_desc"), r.getDouble("s_valor"), r.getString("s_resp"));
        } else {
            servico = new ServicoExterno(r.getInt("s_id"), r.getString("s_desc"), r.getDouble("s_valor"), r.getDouble("s_terc"));
        }

        return new ServicoPrestado(
                r.getInt("id"),
                pet,
                servico,
                r.getDouble("valor_cobrado"),
                r.getDate("data").toLocalDate()
        );
    }
}