package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Tarefa {

    private String titulo, descricao, projetoNome, responsavelLogin, status, dataInicio, dataFimPrevista;

    public Tarefa(String titulo, String descricao, String projetoNome, String responsavelLogin,
                  String status, String dataInicio, String dataFimPrevista) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.projetoNome = projetoNome;
        this.responsavelLogin = responsavelLogin;
        this.status = status;
        this.dataInicio = dataInicio;
        this.dataFimPrevista = dataFimPrevista;
    }

    public void salvarNoBanco(Connection con) {
        try {
            PreparedStatement stmt = con.prepareStatement(
                    "INSERT INTO tarefas VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            stmt.setString(1, titulo);
            stmt.setString(2, descricao);
            stmt.setString(3, projetoNome);
            stmt.setString(4, responsavelLogin);
            stmt.setString(5, status);
            stmt.setString(6, dataInicio);
            stmt.setString(7, dataFimPrevista);

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}