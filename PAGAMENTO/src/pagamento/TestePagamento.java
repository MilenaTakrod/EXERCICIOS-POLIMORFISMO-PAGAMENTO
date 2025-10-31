package pagamento;

public class TestePagamento {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE PAGAMENTO - SOBRESCRITA DE MÉTODOS ===");
        
        System.out.println("\n🎯 DEMONSTRANDO POLIMORFISMO:");
        
        Pagamento[] pagamentos = new Pagamento[3];
        
        pagamentos[0] = new Pagamento(100.0);
        pagamentos[1] = new PagamentoCartao(250.0, "1234567812345678");
        pagamentos[2] = new PagamentoBoleto(75.50, "00193373700000010000500940144816060680935031");
        
        for (int i = 0; i < pagamentos.length; i++) {
            System.out.println("\n--- Pagamento " + (i + 1) + " ---");
            pagamentos[i].processarPagamento();
        }
        
        System.out.println("\n=== FIM DO TESTE AUTOMÁTICO ===");
    }
}