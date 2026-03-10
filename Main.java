import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Adicionar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Emprestar Livro");
            System.out.println("4 - Devolver Livro");
            System.out.println("5 - Excluir Livro");
            System.out.println("6 - Encerrar Programa");
            System.out.println("Escolha um opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {

                case 1:
                    System.out.println("ID do livro: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Titulo: ");
                    String titulo = sc.nextLine();

                    System.out.println("Autor");
                    String autor = sc.nextLine();

                    System.out.println("Ano: ");
                    int ano = sc.nextInt();

                    biblioteca.adicionarLivro(id, titulo, autor, ano);
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    biblioteca.listarLivros();
                    System.out.println("Número do livro para empréstimo: ");
                    int emprestar = sc.nextInt();

                    biblioteca.emprestarLivro(emprestar - 1);
                    break;
                case 4:
                    biblioteca.listarLivros();
                    System.out.println("Número do livro para devolução: ");
                    int devolver = sc.nextInt();

                    biblioteca.devolverLivro(devolver - 1);
                    break;
                case 5:
                    biblioteca.listarLivros();
                    System.out.println("Número do livro para excluir");
                    int excluir = sc.nextInt();

                    biblioteca.excluirLivro(excluir - 1);
                    break;
                case 6:
                    System.out.println("Encerrando sistema, até mais...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 6);

        sc.close();
    }
}