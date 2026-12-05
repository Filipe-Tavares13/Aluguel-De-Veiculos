package br.edu.poo.m0016.dao;

import br.edu.poo.m0016.database.Conexao;
import br.edu.poo.m0016.model.Veiculo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {


    public boolean cadastrar(Veiculo veiculo) {

        String sql = """
            INSERT INTO veiculos
            (marca, modelo, ano, placa, cor, valor_diaria, disponivel)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getMarca());
            stmt.setString(2, veiculo.getModelo());
            stmt.setInt(3, veiculo.getAno());
            stmt.setString(4, veiculo.getPlaca());
            stmt.setString(5, veiculo.getCor());
            stmt.setBigDecimal(6, veiculo.getValorDiaria());
            stmt.setBoolean(7, veiculo.isDisponivel());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1062) {
                System.out.println("Já existe um veículo cadastrado com essa placa!");
            } else {
                System.out.println("Erro ao cadastrar veículo: " + erro.getMessage());
            }

            return false;
        }
    }


    public List<Veiculo> listarTodos() {

        List<Veiculo> veiculos = new ArrayList<>();

        String sql = "SELECT * FROM veiculos";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Veiculo veiculo = new Veiculo();

                veiculo.setIdVeiculo(resultado.getInt("id_veiculo"));
                veiculo.setMarca(resultado.getString("marca"));
                veiculo.setModelo(resultado.getString("modelo"));
                veiculo.setAno(resultado.getInt("ano"));
                veiculo.setPlaca(resultado.getString("placa"));
                veiculo.setCor(resultado.getString("cor"));
                veiculo.setValorDiaria(resultado.getBigDecimal("valor_diaria"));
                veiculo.setDisponivel(resultado.getBoolean("disponivel"));

                veiculos.add(veiculo);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar veículos: " + erro.getMessage());
        }

        return veiculos;
    }


    public boolean atualizar(Veiculo veiculo) {

        String sql = """
            UPDATE veiculos
            SET marca = ?, modelo = ?, ano = ?, placa = ?,
                cor = ?, valor_diaria = ?, disponivel = ?
            WHERE id_veiculo = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getMarca());
            stmt.setString(2, veiculo.getModelo());
            stmt.setInt(3, veiculo.getAno());
            stmt.setString(4, veiculo.getPlaca());
            stmt.setString(5, veiculo.getCor());
            stmt.setBigDecimal(6, veiculo.getValorDiaria());
            stmt.setBoolean(7, veiculo.isDisponivel());

            stmt.setInt(8, veiculo.getIdVeiculo());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1062) {
                System.out.println("Já existe outro veículo cadastrado com essa placa!");
            } else {
                System.out.println("Erro ao atualizar veículo: " + erro.getMessage());
            }

            return false;
        }
    }



    public boolean excluir(int idVeiculo) {

        String sql = "DELETE FROM veiculos WHERE id_veiculo = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idVeiculo);

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1451) {
                System.out.println("Não é possível excluir este veículo porque existem locações vinculadas a ele.");
            } else {
                System.out.println("Erro ao excluir veículo: " + erro.getMessage());
            }

            return false;
        }
    }


}
