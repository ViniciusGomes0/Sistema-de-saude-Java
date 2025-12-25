import dao.UsuarioDAO;
import model.Usuario;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Scanner único para entrada de dados
        Scanner sc = new Scanner(System.in);

        // DAO responsável por cadastro e login
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // Menu inicial do sistema
        System.out.println("=== SISTEMA DE SAÚDE BRASIL+ ===");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Login");
        System.out.print("Escolha: ");
        int opcao = sc.nextInt();
        sc.nextLine();

        // Fluxo de cadastro
        if (opcao == 1) {

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            // Cria o usuário no banco
            usuarioDAO.cadastrar(new Usuario(email, senha));

            System.out.println("Cadastro realizado com sucesso.");
            System.out.println("Reinicie o sistema e faça login.");

        }
        // Fluxo de login
        else if (opcao == 2) {

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            // Verifica se o login é válido
            boolean logado = usuarioDAO.login(email, senha);

            if (logado) {
                System.out.println("\nLogin realizado com sucesso.");
                menuPerfil(sc);
            } else {
                System.out.println("\nEmail ou senha inválidos.");
            }

        } else {
            System.out.println("Opção inválida.");
        }

        sc.close();
    }

    //identifica a escocolha do usuario
    private static void menuPerfil(Scanner sc) {

        System.out.println("\nInforme seu perfil:");
        System.out.println("1 - Médico");
        System.out.println("2 - Paciente");
        System.out.print("Escolha: ");
        int perfil = sc.nextInt();
        sc.nextLine();

        if (perfil == 1) {
            menuMedico(sc);
        } else if (perfil == 2) {
            menuPaciente(sc);
        } else {
            System.out.println("Perfil inválido.");
        }
    }

    //menu medicos
    private static void menuMedico(Scanner sc) {

        int opcao;

        do {
            System.out.println("\n=== PORTAL DO MÉDICO ===");
            System.out.println("1 - Adicionar paciente");
            System.out.println("2 - Listar pacientes");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    // chamada a lógica de cadastro de paciente
                    System.out.println("Funcionalidade de cadastro de paciente.");
                    break;

                case 2:
                    // aqui será chamada a listagem de pacientes
                    System.out.println("Funcionalidade de listagem de pacientes.");
                    break;

                case 0:
                    System.out.println("Logout realizado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    //menu pacientes
    private static void menuPaciente(Scanner sc) {

        int opcao;

        do {
            System.out.println("\n=== PORTAL DO PACIENTE ===");
            System.out.println("1 - Ver meus dados");
            System.out.println("2 - Ver consultas");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    // Exibir dados do paciente logado
                    System.out.println("Exibição dos dados do paciente.");
                    break;

                case 2:
                    // Exibir consultas do paciente
                    System.out.println("Exibição das consultas.");
                    break;

                case 0:
                    System.out.println("Logout realizado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }
}
