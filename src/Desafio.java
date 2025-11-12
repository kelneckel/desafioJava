import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome = "Kely Neckel";
        String tipoConta = "Corrente";
        double saldo = 1600.00;

        System.out.println("********************************");
        System.out.println("Dados iniciais do cliente: ");
        System.out.println("\nNome:               " + nome);
        System.out.println("Tipo de conta:      " + tipoConta);
        System.out.println("Saldo inicial:      R$ " + saldo);
        System.out.println("\n********************************");

        System.out.printf("\nOperações: \n\n");

        String menu = """
                ** Digite sua opção **
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor 
                4 - Sair
                
                """;
        int opçao = 0;
        while(opçao != 4){
            System.out.println(menu);
            opçao = scanner.nextInt();

            if(opçao == 1){
                System.out.println("O seu saldo é de R$" + saldo);
            } else if (opçao == 2) {
                System.out.println("Informe o valor a transferir: ");
                double valorATransferir = scanner.nextLong();
                if (valorATransferir > saldo) {
                    System.out.println("Não há saldo a transferir");
                } else {
                    saldo -= valorATransferir;
                    System.out.println("Novo saldo: " + saldo);
                }
            } else if (opçao == 3) {
                System.out.println("Valor recebido: ");
                double valorAReceber = scanner.nextLong();
                saldo += valorAReceber;
                System.out.println("Saldo atualizado R$ " + saldo);
            } else if(opçao == 4) {
                System.out.println("Programa encerrado!");
            } else {
                System.out.println("Opção inválida");
            }
        }
    }
}