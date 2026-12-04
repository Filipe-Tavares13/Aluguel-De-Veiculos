package br.edu.poo.m0016.dao;

import br.edu.poo.m0016.database.Conexao;
import br.edu.poo.m0016.model.Locacao;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LocacaoDAO {

    public boolean cadastrar(Locacao locacao) {

        String sql = """
                INSERT INTO locacoes
                (id_cliente, id_veiculo, data_inicio, data_fim, valor_total, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, locacao.getIdCliente());
            stmt.setInt(2, locacao.getIdVeiculo());
            stmt.setDate(3, java.sql.Date.valueOf(locacao.getDataInicio()));
            stmt.setDate(4, java.sql.Date.valueOf(locacao.getDataFim()));
            stmt.setBigDecimal(5, locacao.getValorTotal());
            stmt.setString(6, locacao.getStatus());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar locação: " + erro.getMessage());
            return false;
        }
    }
    public List<Locacao> listarTodos() {

        List<Locacao> locacoes = new ArrayList<>();

        String sql = "SELECT * FROM locacoes";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Locacao locacao = new Locacao();

                locacao.setIdLocacao(resultado.getInt("id_locacao"));
                locacao.setIdCliente(resultado.getInt("id_cliente"));
                locacao.setIdVeiculo(resultado.getInt("id_veiculo"));
                locacao.setDataInicio(resultado.getDate("data_inicio").toLocalDate());
                locacao.setDataFim(resultado.getDate("data_fim").toLocalDate());
                locacao.setValorTotal(resultado.getBigDecimal("valor_total"));
                locacao.setStatus(resultado.getString("status"));

                locacoes.add(locacao);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar locações: " + erro.getMessage());
        }

        return locacoes;
    }
    public boolean atualizar(Locacao locacao) {

        String sql = """
            UPDATE locacoes
            SET id_cliente = ?, id_veiculo = ?, data_inicio = ?,
                data_fim = ?, valor_total = ?, status = ?
            WHERE id_locacao = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, locacao.getIdCliente());
            stmt.setInt(2, locacao.getIdVeiculo());
            stmt.setDate(3, java.sql.Date.valueOf(locacao.getDataInicio()));
            stmt.setDate(4, java.sql.Date.valueOf(locacao.getDataFim()));
            stmt.setBigDecimal(5, locacao.getValorTotal());
            stmt.setString(6, locacao.getStatus());
            stmt.setInt(7, locacao.getIdLocacao());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            System.out.println("Erro ao atualizar locação: " + erro.getMessage());
            return false;
        }
    }
    public boolean excluir(int idLocacao) {

        String sql = "DELETE FROM locacoes WHERE id_locacao = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idLocacao);

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {
            System.out.println("Erro ao excluir locação: " + erro.getMessage());
            return false;
        }
    }
}