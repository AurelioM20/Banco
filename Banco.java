import java.util.ArrayList;

public class Banco {
    private ArrayList<Conta> contas;
    private int proximoNumero;

    public Banco() {
        contas = new ArrayList<Conta>();
        proximoNumero = 1;
    }

    public Conta criarConta(int tipo) {
        Conta novaConta;

        if (tipo == 1) {
            novaConta = new ContaCorrente(proximoNumero);
        } else if (tipo == 2) {
            novaConta = new ContaPoupanca(proximoNumero);
        } else {
            return null;
        }

        contas.add(novaConta);
        proximoNumero++;
        return novaConta;
    }

    public Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    public boolean removerConta(int numero) {
        Conta conta = buscarConta(numero);

        if (conta != null) {
            contas.remove(conta);
            return true;
        }

        return false;
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        for (Conta conta : contas) {
            System.out.println(conta);
        }
    }
}