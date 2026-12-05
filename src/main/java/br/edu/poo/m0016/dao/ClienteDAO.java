
package br.edu.poo.m0016.dao;

import br.edu.poo.m0016.database.Conexao;
import br.edu.poo.m0016.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {


    public boolean cadastrar(Cliente cliente) {

        String sql = """
            INSERT INTO clientes
            (nome, cpf, telefone, cep, logradouro, numero,
             complemento, bairro, cidade, uf)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getCep());
            stmt.setString(5, cliente.getLogradouro());
            stmt.setString(6, cliente.getNumero());
            stmt.setString(7, cliente.getComplemento());
            stmt.setString(8, cliente.getBairro());
            stmt.setString(9, cliente.getCidade());
            stmt.setString(10, cliente.getUf());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1062) {
                System.out.println("Já existe um cliente cadastrado com esse CPF!");
            } else {
                System.out.println("Erro ao cadastrar cliente: " + erro.getMessage());
            }

            return false;
        }
    }


    public List<Cliente> listarTodos() {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(resultado.getInt("id_cliente"));
                cliente.setNome(resultado.getString("nome"));
                cliente.setCpf(resultado.getString("cpf"));
                cliente.setTelefone(resultado.getString("telefone"));
                cliente.setCep(resultado.getString("cep"));
                cliente.setLogradouro(resultado.getString("logradouro"));
                cliente.setNumero(resultado.getString("numero"));
                cliente.setComplemento(resultado.getString("complemento"));
                cliente.setBairro(resultado.getString("bairro"));
                cliente.setCidade(resultado.getString("cidade"));
                cliente.setUf(resultado.getString("uf"));

                clientes.add(cliente);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao listar clientes: " + erro.getMessage());
        }

        return clientes;
    }


    public boolean atualizar(Cliente cliente) {

        String sql = """
            UPDATE clientes
            SET nome = ?, cpf = ?, telefone = ?, cep = ?,
                logradouro = ?, numero = ?, complemento = ?,
                bairro = ?, cidade = ?, uf = ?
            WHERE id_cliente = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getCep());
            stmt.setString(5, cliente.getLogradouro());
            stmt.setString(6, cliente.getNumero());
            stmt.setString(7, cliente.getComplemento());
            stmt.setString(8, cliente.getBairro());
            stmt.setString(9, cliente.getCidade());
            stmt.setString(10, cliente.getUf());

            stmt.setInt(11, cliente.getIdCliente());

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1062) {
                System.out.println("Já existe outro cliente cadastrado com esse CPF!");
            } else {
                System.out.println("Erro ao atualizar cliente: " + erro.getMessage());
            }

            return false;
        }
    }




    public boolean excluir(int idCliente) {

        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idCliente);

            return stmt.executeUpdate() > 0;

        } catch (SQLException erro) {

            if (erro.getErrorCode() == 1451) {
                System.out.println("Não é possível excluir este cliente porque existem locações vinculadas a ele.");
            } else {
                System.out.println("Erro ao excluir cliente: " + erro.getMessage());
            }

            return false;
        }
    }



}
