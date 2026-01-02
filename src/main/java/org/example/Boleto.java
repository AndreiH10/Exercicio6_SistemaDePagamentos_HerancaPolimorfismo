package org.example;

public class Boleto extends Pagamento{
    @Override
    public void processar() {
        System.out.println("Pagamento no boleto cofirmado");
    }
}
