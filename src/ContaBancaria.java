public class ContaBancaria {

    private String titular;
    private String agencia;
    private String conta;
    private double saldo;

    public ContaBancaria(String titular, String agencia, String conta, double saldo) {
        this.titular = titular;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
    }
    
}
