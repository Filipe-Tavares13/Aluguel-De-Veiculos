package br.edu.poo.m0016;

import br.edu.poo.m0016.dao.LocacaoDAO;

public class Main {
    public static void main(String[] args) {

        LocacaoDAO locacaoDAO = new LocacaoDAO();

        boolean sucesso = locacaoDAO.excluir(2);

        if (sucesso) {
            System.out.println("Locação excluída com sucesso!");
        } else {
            System.out.println("Não foi possível excluir a locação.");
        }
    }
}