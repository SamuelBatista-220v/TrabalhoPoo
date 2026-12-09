package REPOSITORY.mysql;

import MODEL.Servico;
import MODEL.ServicoExterno;
import MODEL.ServicoInterno;
import REPOSITORY.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

public class ServicoRepositoryMySql implements Repository<Servico> {

    @Override
    public void adicionar(Servico servico) {
        String sql = "INSERT INTO servico (id, descricao, valor, tipo, responsavel, valor_terceirizado) VALUES (?, ?, ?, ?, ?, ?)";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, servico.getId());
            comando.setString(2, servico.getDescricao());
            comando.setDouble(3, servico.getValor());

            if (servico instanceof ServicoInterno interno) {
                comando.setString(4, "INTERNO");
                comando.setString(5, interno.getCrmv());
                comando.setNull(6, Types.DOUBLE);
            } else if (servico instanceof ServicoExterno externo) {
                comando.setString(4, "EXTERNO");
                comando.setNull(5, Types.VARCHAR);
                comando.setDouble(6, externo.getValorTerceirizado());
            }

            comando.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir serviço.", e);
        }
    }

    @Override
    public Servico buscarPorId(int id) {
        String sql = "SELECT id, descricao, valor, tipo, responsavel, valor_terceirizado FROM servico WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            ResultSet resultado = comando.executeQuery();
            if (resultado.next()) {
                return montarServico(resultado);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar serviço.", e);
        }
        return null;
    }

    @Override
    public ArrayList<Servico> listar() {
        ArrayList<Servico> servicos = new ArrayList<>();
        String sql = "SELECT id, descricao, valor, tipo, responsavel, valor_terceirizado FROM servico";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql);
                ResultSet resultado = comando.executeQuery()
        ) {
            while (resultado.next()) {
                servicos.add(montarServico(resultado));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar serviços.", e);
        }
        return servicos;
    }

    @Override
    public boolean alterar(int id, Servico servico) {
        String sql = "UPDATE servico SET descricao = ?, valor = ?, tipo = ?, responsavel = ?, valor_terceirizado = ? WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setString(1, servico.getDescricao());
            comando.setDouble(2, servico.getValor());

            if (servico instanceof ServicoInterno interno) {
                comando.setString(3, "INTERNO");
                comando.setString(4, interno.getCrmv());
                comando.setNull(5, Types.DOUBLE);
            } else if (servico instanceof ServicoExterno externo) {
                comando.setString(3, "EXTERNO");
                comando.setNull(4, Types.VARCHAR);
                comando.setDouble(5, externo.getValorTerceirizado());
            }

            comando.setInt(6, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar serviço.", e);
        }
    }

    @Override
    public boolean remover(int id) {
        String sql = "DELETE FROM servico WHERE id = ?";
        try (
                Connection conexao = Conexao.getConexao();
                PreparedStatement comando = conexao.prepareStatement(sql)
        ) {
            comando.setInt(1, id);
            return comando.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover serviço.", e);
        }
    }

    private Servico montarServico(ResultSet r) throws SQLException {
        int id = r.getInt("id");
        String descricao = r.getString("descricao");
        double valor = r.getDouble("valor");
        String tipo = r.getString("tipo");

        if ("INTERNO".equalsIgnoreCase(tipo)) {
            return new ServicoInterno(id, descricao, valor, r.getString("responsavel"));
        } else {
            return new ServicoExterno(id, descricao, valor, r.getDouble("valor_terceirizado"));
        }
    }
}