package br.edu.poo.m0016;

import br.edu.poo.m0016.dao.VeiculoDAO;

public class Main {
    public static void main(String[] args) {

        VeiculoDAO veiculoDAO = new VeiculoDAO();

        boolean sucesso = veiculoDAO.excluir(1);

        if (sucesso) {
            System.out.println("Veículo excluído com sucesso!");
        } else {
            System.out.println("Não foi possível excluir o veículo.");
        }
    }
}