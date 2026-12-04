package br.edu.poo.m0016.database;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private static final String URL = dotenv.get(
            "DB_URL",
            "jdbc:mysql://localhost:3306/locadora_veiculos"
    );

    private static final String USUARIO = dotenv.get("DB_USER", "locadora");
    private static final String SENHA = dotenv.get("DB_PASSWORD", "");

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
