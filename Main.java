import model.Book;
import model.User;
import service.LibraryService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        Scanner sc = new Scanner(System.in);

        int bookIdCounter = 1;
        int userIdCounter = 1;

        while (true) {
            System.out.println("\n=== Sistema de Biblioteca ===");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Cadastrar usuário");
            System.out.println("3. Listar livros");
            System.out.println("4. Listar usuários");
            System.out.println("5. Emprestar livro");
            System.out.println("6. Devolver livro");
            System.out.println("7. Listar empréstimos");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int option = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (option) {
                case 1 -> {
                    System.out.print("Título: ");
                    String title = sc.nextLine();
                    System.out.print("Autor: ");
                    String author = sc.nextLine();
                    System.out.print("Ano: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    library.addBook(new Book(bookIdCounter++, title, author, year));
                    System.out.println("Livro cadastrado!");
                }
                case 2 -> {
                    System.out.print("Nome: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    library.addUser(new User(userIdCounter++, name, email));
                    System.out.println("Usuário cadastrado!");
                }
                case 3 -> {
                    System.out.println("Livros:");
                    for (Book b : library.getBooks()) System.out.println(b);
                }
                case 4 -> {
                    System.out.println("Usuários:");
                    for (User u : library.getUsers()) System.out.println(u);
                }
                case 5 -> {
                    System.out.print("ID do livro: ");
                    int bId = sc.nextInt();
                    System.out.print("ID do usuário: ");
                    int uId = sc.nextInt();
                    sc.nextLine();
                    if (library.loanBook(bId, uId)) System.out.println("Empréstimo realizado!");
                    else System.out.println("Erro: livro indisponível ou IDs inválidos.");
                }
                case 6 -> {
                    System.out.print("ID do livro: ");
                    int bId = sc.nextInt();
                    sc.nextLine();
                    if (library.returnBook(bId)) System.out.println("Livro devolvido!");
                    else System.out.println("Erro: livro não está emprestado ou ID inválido.");
                }
                case 7 -> {
                    System.out.println("Empréstimos ativos:");
                    for (var l : library.getLoans()) System.out.println(l);
                }
                case 0 -> {
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}
