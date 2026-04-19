package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class Equipe {

    private String nome;
    private String descricao;
    private List<Usuario> membros = new ArrayList<>();

    public Equipe(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public void adicionarMembro(Usuario u) {
        membros.add(u);
    }

    public void salvarNoBanco(Connection con) {

        try {
            PreparedStatement stmt = con.prepareStatement(
                    "INSERT INTO equipes (nome, descricao) VALUES (?, ?)"
            );

            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            stmt.executeUpdate();

            for (Usuario u : membros) {

                PreparedStatement stmt2 = con.prepareStatement(
                        "INSERT INTO equipe_usuarios (equipe_nome, usuario_login) VALUES (?, ?)"
                );

                stmt2.setString(1, nome);
                stmt2.setString(2, u.getLogin());
                stmt2.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}