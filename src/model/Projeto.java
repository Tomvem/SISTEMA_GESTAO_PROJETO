package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Projeto {

    private int id;
    private String nome, descricao, dataInicio, dataFimPrevisto, status, gerenteLogin;

    public Projeto(String nome, String descricao, String dataInicio, String dataFimPrevisto, String status, String gerenteLogin) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFimPrevisto = dataFimPrevisto;
        this.status = status;
        this.gerenteLogin = gerenteLogin;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public void exibir() {
        System.out.println("\n📁 Projeto: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Status: " + status);
        System.out.println("Gerente: " + gerenteLogin);
    }

    public boolean salvarNoBanco(Connection con) {

        if (con == null) {
            System.out.println(" Sem conexão com o banco!");
            return false;
        }

        String sql = "INSERT INTO projetos (nome, descricao, data_inicio, data_fim_previsto, status, gerente_login) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            stmt.setString(3, dataInicio);
            stmt.setString(4, dataFimPrevisto);
            stmt.setString(5, status);
            stmt.setString(6, gerenteLogin);

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println(" Erro ao salvar projeto!");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean existeProjeto(Connection con, String nome) {

        String sql = "SELECT * FROM projetos WHERE nome = ?";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}