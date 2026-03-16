public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero) {
        super(numero);
    }

    @Override
    public void mostrarDados() {
        System.out.println("Conta Poupança: " + numero + " | Saldo: " + saldo);
    }
}