package br.edu.poo.m0016;

import br.edu.poo.m0016.dao.ClienteDAO;
import br.edu.poo.m0016.model.Cliente;

public class Main {

    public static void main(String[] args) {

        // Cria um cliente fictício para o teste
        Cliente cliente = new Cliente(
                "Cliente Teste",
                "00000000000",
                "87999999999",
                "56500000"
        );

        // Cria o objeto responsável pelo acesso ao banco
        ClienteDAO clienteDAO = new ClienteDAO();

        // Tenta cadastrar o cliente
        boolean sucesso = clienteDAO.cadastrar(cliente);

        if (sucesso) {
            System.out.println("Cliente cadastrado com sucesso!");
        } else {
            System.out.println("Não foi possível cadastrar o cliente.");
        }
    }
}
