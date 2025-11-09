public class Conta {
    private double saldo;
    private double limite;
    
    public Conta(double saldo, double limite) {
        this.saldo = saldo;
        this.limite = limite;
    }
    
    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor > (saldo + limite)) {
            throw new SaldoInsuficienteException("Saldo insuficiente! Valor disponível: " + (saldo + limite));
        }
        saldo -= valor;
        System.out.println("Saque realizado com sucesso! Novo saldo: " + saldo);
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public static void main(String[] args) {
        Conta conta = new Conta(1000.0, 500.0);
        
        try {
            conta.sacar(2000.0); // Tentativa de saque que excede o limite
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}