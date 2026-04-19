import java.sql.Connection;

import Service.ProjetoService;
import Service.UsuarioService;
import connection.Conexao;
import model.Usuario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = Conexao.conectar();

        if (con == null) {
            System.out.println(" Não foi possível conectar ao banco. Encerrando...");
            return;
        }

        Scanner sc = new Scanner(System.in);

        UsuarioService UsuarioService = new UsuarioService();
        ProjetoService projetoService = new ProjetoService();

        int escolha;
        Usuario usuarioLogado = null;

        //  MENU INICIAL
        do {
            System.out.println("\n=== BEM-VINDO ===");
            System.out.println("1 - Já tenho cadastro (Login)");
            System.out.println("2 - Não tenho cadastro (Cadastrar)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {

                case 1 -> {
                    usuarioLogado = UsuarioService.fazerLogin(con);

                    if (usuarioLogado == null) {
                        System.out.println(" Falha no login! Tente novamente.");
                    }
                }

                case 2 -> {
                    UsuarioService.cadastrar(con);
                    System.out.println("👉 Agora faça login!");
                }

                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }

                default -> System.out.println(" Opção inválida!");
            }

        } while (usuarioLogado == null);

        //  MENU PRINCIPAL
        int op;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Criar Projeto");
            System.out.println("3 - Listar Projetos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> UsuarioService.cadastrar(con);
                case 2 -> projetoService.cadastrar(con, usuarioLogado);
                case 3 -> projetoService.listar(con);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println(" Opção inválida!");
            }

        } while (op != 0);

        sc.close();
    }
}