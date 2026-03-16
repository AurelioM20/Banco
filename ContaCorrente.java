public class ContaCorrente extends Conta {

    public ContaCorrente(int numero) {
        super(numero);
    }

    @Override
    public String getTipo() {
        return "Conta Corrente";
    }
}