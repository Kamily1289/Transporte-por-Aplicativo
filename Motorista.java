public abstract class Motorista {
    protected String nome;
    protected double TotaloDoPagamento;
    protected int numeroDeCorridas; 


public Motorista(String Z, double x, int w){
    this.nome= Z;
    this.TotaloDoPagamento= x;
    this.numeroDeCorridas= w;

}
public abstract double calcularPagamentoTotal();

public double getTotalDoPagamento(){
    return TotaloDoPagamento;
}
public abstract String toString();

}

