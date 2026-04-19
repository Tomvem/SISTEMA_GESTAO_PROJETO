package Service;


import model.Tarefa;

import java.sql.Connection;
import java.util.Scanner;

public class TarefaService {

    private Scanner sc = new Scanner(System.in);

    public void cadastrar(Connection con) {

        System.out.println("\n=== CADASTRAR TAREFA ===");

        System.out.print("Título: ");
        String titulo = sc.nextLine();

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        System.out.print("Nome do projeto: ");
        String projetoNome = sc.nextLine();

        System.out.print("Login do responsável: ");
        String responsavel = sc.nextLine();

        System.out.print("Status: ");
        String status = sc.nextLine();

        System.out.print("Data de início: ");
        String dataInicio = sc.nextLine();

        System.out.print("Data fim prevista: ");
        String dataFim = sc.nextLine();

        Tarefa tarefa = new Tarefa(
                titulo,
                descricao,
                projetoNome,
                responsavel,
                status,
                dataInicio,
                dataFim
        );

        tarefa.salvarNoBanco(con);

        System.out.println(" Tarefa cadastrada com sucesso!");
    }
}