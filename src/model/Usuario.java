package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Usuario {

    private int id;
    private String nome, cpf, email, cargo, login, senha;

    public Usuario(int id, String nome, String cpf, String email, String cargo, String login, String senha) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public boolean salvarNoBanco(Connection con) {

        String sql = "INSERT INTO usuarios (nome, cpf, email, cargo, login, senha) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nome.trim());
            stmt.setString(2, cpf.trim());
            stmt.setString(3, email.trim());
            stmt.setString(4, cargo.trim());
            stmt.setString(5, login.trim());
            stmt.setString(6, senha.trim());

            stmt.executeUpdate();
            return true;

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            System.out.println("CPF, email ou login já existe!");
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}