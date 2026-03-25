package Decoradores;

import Bebidas.Bebidas;

public class CanelaDecorator implements Bebidas {

    private final Bebidas bebidas;
    public CanelaDecorator(Bebidas bebidas) {
        this.bebidas = bebidas;
    }
    @Override
    public String getDescricao() {
        return bebidas.getDescricao() + "Com Canela ";
    }

    @Override
    public double getPreco() {
        return bebidas.getPreco() + 1.50;
    }
}
