package pagamento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PagamentoBoleto extends Pagamento {
    private String codigoBarras;
    private LocalDate dataVencimento;
    
    public PagamentoBoleto() {
        super();
        this.dataVencimento = LocalDate.now().plusDays(5); // Vencimento em 5 dias
    }
    
    public PagamentoBoleto(double valor, String codigoBarras) {
        super(valor);
        this.codigoBarras = codigoBarras;
        this.dataVencimento = LocalDate.now().plusDays(5);
    }
    
    public void processarPagamento() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String vencimentoFormatado = dataVencimento.format(formatter);
        
        System.out.println("📄 Processando pagamento via boleto bancário");
        System.out.println("   Código de barras: " + codigoBarras);
        System.out.println("   Valor: R$ " + valor);
        System.out.println("   Vencimento: " + vencimentoFormatado);
        System.out.println("   Status: 📋 Boleto gerado com sucesso!");
    }
    
    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }
    
    public String getCodigoBarras() {
        return codigoBarras;
    }
    
    public LocalDate getDataVencimento() {
        return dataVencimento;
    }
}