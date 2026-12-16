import java.util.Scanner;

public class BankFlow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("BANKFLOW | SISTEMA BANCÁRIO \n");

        //DADOS DO CLIENTE

        String nomeTitular = "Victoria Monteiro";
        String tipoConta = "Corrente";
        double saldoContaInicial = 5000.00;

        System.out.println("Nome: " + nomeTitular + "\n"
                + "Tipo da conta: " + tipoConta);
        System.out.printf("Saldo: R$ %.2f%n", saldoContaInicial);
        System.out.println("\n");

        // MENU DE OPÇÕES

        System.out.println("MENU PRINCIPAL");

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("1- Consultar saldo");
            System.out.println("2- Receber valor");
            System.out.println("3- Transferir valor");
            System.out.println("4- Sair");

            System.out.println("Digite a opção desejada: ");

            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("Seu saldo é de: R$ %.2f%n", saldoContaInicial);
                    break;
                case 2:
                    System.out.println("Informe o valor a receber:");
                    double valorRecebido = input.nextDouble();

                    if (valorRecebido > 0) {
                        saldoContaInicial += valorRecebido;
                        System.out.printf("Saldo atualizado: R$ %.2f%n", saldoContaInicial);
                    } else {
                        System.out.println("Valor inválido!");
                    }
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja transferir:");
                    double valorTransferencia = input.nextDouble();

                    if (valorTransferencia > 0 && valorTransferencia <= saldoContaInicial) {
                        saldoContaInicial -= valorTransferencia;
                        System.out.printf("Saldo atualizado: R$ %.2f%n", saldoContaInicial);
                    } else if (valorTransferencia > saldoContaInicial) {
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
}
