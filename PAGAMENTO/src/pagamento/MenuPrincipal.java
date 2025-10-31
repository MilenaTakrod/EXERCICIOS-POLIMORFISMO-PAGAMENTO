package pagamento;

import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SISTEMA DE PAGAMENTOS - SOBRESCRITA DE MÉTODOS ===");
        
        int opcao;
        do {
            System.out.println("\n💳 MENU PRINCIPAL:");
            System.out.println("1 - Processar pagamento genérico");
            System.out.println("2 - Processar pagamento com cartão");
            System.out.println("3 - Processar pagamento com boleto");
            System.out.println("4 - Demonstração de polimorfismo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            
            switch (opcao) {
                case 1:
                    System.out.print("\nDigite o valor do pagamento: R$ ");
                    double valor1 = scanner.nextDouble();
                    Pagamento pagamento1 = new Pagamento(valor1);
                    pagamento1.processarPagamento();
                    break;
                    
                case 2:
                    System.out.print("\nDigite o valor do pagamento: R$ ");
                    double valor2 = scanner.nextDouble();
                    scanner.nextLine(); // Limpar buffer
                    System.out.print("Digite o número do cartão (16 dígitos): ");
                    String numeroCartao = scanner.nextLine();
                    
                    PagamentoCartao pagamento2 = new PagamentoCartao(valor2, numeroCartao);
                    pagamento2.processarPagamento();
                    break;
                    
                case 3:
                    System.out.print("\nDigite o valor do pagamento: R$ ");
                    double valor3 = scanner.nextDouble();
                    scanner.nextLine(); // Limpar buffer
                    System.out.print("Digite o código de barras: ");
                    String codigoBarras = scanner.nextLine();
                    
                    PagamentoBoleto pagamento3 = new PagamentoBoleto(valor3, codigoBarras);
                    pagamento3.processarPagamento();
                    break;
                    
                case 4:
                    // Executa a demonstração de polimorfismo
                    TestePagamento.main(null);
                    break;
                    
                case 0:
                    System.out.println("👋 Saindo do sistema...");
                    break;
                    
                default:
                    System.out.println("❌ Opção inválida!");
            }
            
            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
                scanner.nextLine();
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
}