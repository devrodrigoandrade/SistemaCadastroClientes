import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE CLIENTES =====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Buscar Cliente");
            System.out.println("4 - Remover Cliente");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    Cliente cliente = new Cliente(nome, email, telefone);

                    clientes.add(cliente);

                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:

                    if (clientes.isEmpty()) {

                        System.out.println("Nenhum cliente cadastrado.");

                    } else {

                        System.out.println("\n===== CLIENTES CADASTRADOS =====");

                        for (Cliente c : clientes) {

                            System.out.println(c);
                            System.out.println("--------------------");

                        }
                    }

                    break;

                case 3:

                    System.out.print("Digite o nome do cliente: ");
                    String nomeBusca = scanner.nextLine();

                    boolean encontrado = false;

                    for (Cliente c : clientes) {

                        if (c.getNome().equalsIgnoreCase(nomeBusca)) {

                            System.out.println("\nCliente encontrado:");
                            System.out.println(c);

                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {

                        System.out.println("Cliente não encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Digite o nome do cliente para remover: ");
                    String nomeRemover = scanner.nextLine();

                    boolean removido = false;

                    for (int i = 0; i < clientes.size(); i++) {

                        if (clientes.get(i).getNome().equalsIgnoreCase(nomeRemover)) {

                            clientes.remove(i);

                            System.out.println("Cliente removido com sucesso!");

                            removido = true;
                            break;
                        }
                    }

                    if (!removido) {

                        System.out.println("Cliente não encontrado.");
                    }

                    break;

                case 5:

                    System.out.println("Sistema encerrado.");
                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}