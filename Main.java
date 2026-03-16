import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Banco banco = new Banco();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    listarContas();
                    break;
                case 3:
                    depositar();
                    break;
                case 4:
                    sacar();
                    break;
                case 5:
                    transferir();
                    break;
                case 6:
                    consultarSaldo();
                    break;
                case 7:
                    excluirConta();
                    break;
                case 8:
                    exibirHistorico();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n===== BANCO JAVA =====");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Listar contas");
        System.out.println("3 - Depositar");
        System.out.println("4 - Sacar");
        System.out.println("5 - Transferir");
        System.out.println("6 - Consultar saldo");
        System.out.println("7 - Excluir conta");
        System.out.println("8 - Histórico de operações");
        System.out.println("0 - Sair");
    }

    public static void criarConta() {
        System.out.println("\n1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");

        int tipo = lerInteiro("Tipo da conta: ");
        Conta conta = banco.criarConta(tipo);

        if (conta != null) {
            System.out.println("Conta criada com sucesso.");
            System.out.println(conta);
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    public static void listarContas() {
        banco.listarContas();
    }

    public static void depositar() {
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        double valor = lerDouble("Valor do depósito: ");
        conta.depositar(valor);
        System.out.println("Depósito realizado.");
    }

    public static void sacar() {
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        double valor = lerDouble("Valor do saque: ");

        if (conta.sacar(valor)) {
            System.out.println("Saque realizado.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public static void transferir() {
        int origemNumero = lerInteiro("Conta origem: ");
        int destinoNumero = lerInteiro("Conta destino: ");

        Conta origem = banco.buscarConta(origemNumero);
        Conta destino = banco.buscarConta(destinoNumero);

        if (origem == null || destino == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        double valor = lerDouble("Valor da transferência: ");

        if (origem.transferir(destino, valor)) {
            System.out.println("Transferência realizada.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public static void consultarSaldo() {
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        System.out.println("Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
    }

    public static void excluirConta() {
        int numero = lerInteiro("Número da conta: ");

        if (banco.removerConta(numero)) {
            System.out.println("Conta removida com sucesso.");
        } else {
            System.out.println("Conta não encontrada.");
        }
    }

    public static void exibirHistorico() {
        int numero = lerInteiro("Número da conta: ");
        Conta conta = banco.buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        for (String item : conta.getHistorico()) {
            System.out.println("- " + item);
        }
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor válido.");
            }
        }
    }
}