package pagamento;

public class PagamentoCartao extends Pagamento {
    private String numeroCartao;
    
    public PagamentoCartao() {
        super();
    }
    
    public PagamentoCartao(double valor, String numeroCartao) {
        super(valor);
        this.numeroCartao = numeroCartao;
    }
    
    public void processarPagamento() {
        String cartaoMascarado = "****-****-****-" + numeroCartao.substring(12);
        System.out.println("💳 Processando pagamento via cartão de crédito");
        System.out.println("   Número do cartão: " + cartaoMascarado);
        System.out.println("   Valor: R$ " + valor);
        System.out.println("   Status: ✅ Pagamento aprovado!");
    }
    
    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }
    
    public String getNumeroCartao() {
        return numeroCartao;
    }
}