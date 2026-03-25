package Decoradores;

import Bebidas.Bebidas;

public class ChantillyDecorator implements Bebidas {

    private final Bebidas bebidas;
    public ChantillyDecorator(Bebidas bebidas) {
        this.bebidas = bebidas;
    }

    @Override
    public String getDescricao() {
        return bebidas.getDescricao() + "Com Chantilly ";
    }

    @Override
    public double getPreco() {
        return bebidas.getPreco() + 3.00;
    }
}
