package org.example;

public class CartaoCredito extends Pagamento{
    @Override
    public void processar() {
        System.out.println("Pagamento no crédito cofirmado");
    }
}
