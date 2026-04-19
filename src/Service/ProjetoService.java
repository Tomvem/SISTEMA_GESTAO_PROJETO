package Service;
import model.Projeto;
import model.Usuario;
import java.sql.*;
import java.util.Scanner;

public class ProjetoService {

    private Scanner sc = new Scanner(System.in);

    public void cadastrar(Connection con, Usuario usuarioLogado) {

        if (con == null) {
            System.out.println(" Sem conexão!");
            return;
        }

        System.out.println("\n=== NOVO PROJETO ===");

        String nome;

        while (true) {
            System.out.print("Nome: ");
            nome = sc.nextLine();

            if (existeProjeto(con, nome)) {
                System.out.println(" Já existe!");
            } else break;
        }

        System.out.print("Descrição: ");
        String desc = sc.nextLine();

        System.out.print("Data início: ");
        String inicio = sc.nextLine();

        System.out.print("Data fim: ");
        String fim = sc.nextLine();

        String status = "planejado";

        String sql = "INSERT INTO projetos (nome, descricao, data_inicio, data_fim_previsto, status, gerente_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, desc);
            stmt.setString(3, inicio);
            stmt.setString(4, fim);
            stmt.setString(5, status);
            stmt.setInt(6, usuarioLogado.getId());

            stmt.executeUpdate();

            System.out.println(" Projeto criado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean existeProjeto(Connection con, String nome) {

        return Projeto.existeProjeto(con, nome);
    }

    public void listar(Connection con) {

        String sql = "SELECT * FROM projetos";

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println("\n📁 " + rs.getString("nome"));
                System.out.println("Status: " + rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}