package Service;

import model.Usuario;
import java.sql.*;

import java.util.Scanner;

public class UsuarioService {

    private Scanner sc = new Scanner(System.in);

    public Usuario fazerLogin(Connection con) {

        if (con == null) {
            System.out.println(" Sem conexão com o banco!");
            return null;
        }

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        String sql = "SELECT * FROM usuarios WHERE login = ? AND senha = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, senha);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println(" Login realizado!");

                // Cria um objeto Usuario com os dados retornados do banco
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("email"),
                        rs.getString("cargo"),
                        rs.getString("login"),
                        rs.getString("senha")
                );
            } else {
                System.out.println(" Login inválido!");
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public void cadastrar(Connection con) {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Cargo: ");
        String cargo = sc.nextLine();

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Usuario usuario = new Usuario(0, nome, cpf, email, cargo, login, senha);

        if (usuario.salvarNoBanco(con)) {
            System.out.println(" Cadastrado!");
        } else {
            System.out.println(" Erro ao cadastrar!");
        }
    }
}