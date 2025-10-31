package pagamento;

public class Pagamento {
    protected double valor;
    
    public Pagamento() {
        this.valor = 0.0;
    }
    
    public Pagamento(double valor) {
        this.valor = valor;
    }
    public void processarPagamento() {
        System.out.println("💳 Processando pagamento genérico - Valor: R$ " + valor);
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    
    public double getValor() {
        return valor;
    }
}