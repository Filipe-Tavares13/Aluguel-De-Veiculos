
package br.edu.poo.m0016;

import br.edu.poo.m0016.dao.ClienteDAO;

public class Main {

    public static void main(String[] args) {

        ClienteDAO clienteDAO = new ClienteDAO();

        // Exclui o cliente que possui ID 1
        boolean sucesso = clienteDAO.excluir(1);

        if (sucesso) {
            System.out.println("Cliente excluído com sucesso!");
        } else {
            System.out.println("Não foi possível excluir o cliente.");
        }
    }
}
