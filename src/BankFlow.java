import java.util.Scanner;

public class BankFlow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("BANKFLOW | SISTEMA BANCÁRIO \n");

        //DADOS DO CLIENTE

        String nomeTitular = "Victoria Monteiro";
        String tipoConta = "Corrente";
        double saldoAtual = 5000.00;

        System.out.println("Nome: " + nomeTitular + "\n"
                + "Tipo da conta: " + tipoConta);
        System.out.printf("Saldo: R$ %.2f%n", saldoAtual);
        System.out.println("\n");

        // MENU DE OPÇÕES

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("MENU PRINCIPAL");

            exibirMenu();

            System.out.println("Digite a opção desejada: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    consultarSaldo(saldoAtual);
                    break;
                case 2:
                    System.out.println("Informe o valor a receber:");
                    double valorRecebido = input.nextDouble();

                    if (valorRecebido > 0) {
                        saldoAtual += valorRecebido;
                        System.out.printf("Saldo atualizado: R$ %.2f%n", saldoAtual);
                    } else {
                        System.out.println("Valor inválido!");
                    }
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja transferir:");
                    double valorTransferencia = input.nextDouble();

                    if (valorTransferencia > 0 && valorTransferencia <= saldoAtual) {
                        saldoAtual -= valorTransferencia;
                        System.out.printf("Saldo atualizado: R$ %.2f%n", saldoAtual);
                    } else if (valorTransferencia > saldoAtual) {
                        System.out.println("Saldo insuficiente!");
                    } else {
                        System.out.println("Valor inválido!");
                    }
                    break;
                case 4:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    public static void exibirMenu() {
        System.out.println("1- Consultar saldo");
        System.out.println("2- Receber valor");
        System.out.println("3- Transferir valor");
        System.out.println("4- Sair");
    }

    public static void consultarSaldo(double saldo) {
        System.out.printf("Seu saldo é de: R$ %.2f%n", saldo);
    }
}
