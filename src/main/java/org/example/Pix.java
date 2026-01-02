package org.example;

public class Pix extends Pagamento {
    @Override
    public void processar(){
        System.out.println("Pagamento no pix cofirmado");
    }
}

