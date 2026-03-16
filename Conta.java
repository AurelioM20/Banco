import java.util.ArrayList;

public abstract class Conta {
    private int numero;
    private double saldo;
    private ArrayList<String> historico;

    public Conta(int numero) {
        this.numero = numero;
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
        adicionarHistorico("Conta criada.");
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public ArrayList<String> getHistorico() {
        return historico;
    }

    public void adicionarHistorico(String operacao) {
        historico.add(operacao);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            adicionarHistorico("Depósito de R$ " + String.format("%.2f", valor));
        }
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            return false;
        }

        if (saldo >= valor) {
            saldo -= valor;
            adicionarHistorico("Saque de R$ " + String.format("%.2f", valor));
            return true;
        }

        adicionarHistorico("Tentativa de saque sem saldo suficiente: R$ " + String.format("%.2f", valor));
        return false;
    }

    public boolean transferir(Conta destino, double valor) {
        if (destino == null || valor <= 0) {
            return false;
        }

        if (this.sacar(valor)) {
            destino.depositar(valor);
            this.adicionarHistorico("Transferência enviada para conta " + destino.getNumero()
                    + " no valor de R$ " + String.format("%.2f", valor));
            destino.adicionarHistorico("Transferência recebida da conta " + this.getNumero()
                    + " no valor de R$ " + String.format("%.2f", valor));
            return true;
        }

        return false;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Tipo: " + getTipo() +
                " | Número: " + numero +
                " | Saldo: R$ " + String.format("%.2f", saldo);
    }
}