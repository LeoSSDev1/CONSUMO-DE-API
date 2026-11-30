package br.edu.fatecpg.cotacao;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CotacaoService service = new CotacaoService();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== COTAÇÃO DE MOEDAS ===");
            System.out.println("1. Dólar (USD-BRL)");
            System.out.println("2. Euro (EUR-BRL)");
            System.out.println("3. Bitcoin (BTC-BRL)");
            System.out.println("4. Outro par (ex: GBP-BRL)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Digite apenas números.");
                continue;
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            String par = switch (opcao) {
                case 1 -> "USD-BRL";
                case 2 -> "EUR-BRL";
                case 3 -> "BTC-BRL";
                case 4 -> {
                    System.out.print("Digite o par (ex: GBP-BRL): ");
                    yield scanner.nextLine().trim().toUpperCase();
                }
                case 0 -> null;
                default -> {
                    System.out.println("Opção inválida!");
                    yield null;
                }
            };

            if (par != null) {
                try {
                    System.out.println(service.consultar(par));
                } catch (Exception e) {
                    System.out.println("Erro na consulta: " + e.getMessage());
                }
            }
        }
        System.out.println("Programa finalizado.");
    }
}
