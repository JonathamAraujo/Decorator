package Decoradores;

import Bebidas.Bebidas;

public class LeiteExtraDecorator implements Bebidas {

    private final Bebidas bebidas;
    public LeiteExtraDecorator(Bebidas bebidas) {
        this.bebidas = bebidas;
    }

    @Override
    public String getDescricao() {
        return bebidas.getDescricao() + "Com Leite Extra ";
    }

    @Override
    public double getPreco() {
        return bebidas.getPreco() + 2.00;
    }
}
