package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static Connection conectar() {

        String url =  "jdbc:mysql://localhost:3306/sistemaGestao?serverTimezone=America/Sao_Paulo&useUnicode=true&characterEncoding=UTF-8";
        String usuario = "root";
        String senha = "";
        try {
            Connection con = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conectado com sucesso!");
            return con;

        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco.");
            e.printStackTrace();
            return null;
        }
    }
}