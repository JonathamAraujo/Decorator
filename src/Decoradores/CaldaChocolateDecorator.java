package Decoradores;

import Bebidas.Bebidas;

public class CaldaChocolateDecorator implements Bebidas {

    private final Bebidas bebidas;
    public CaldaChocolateDecorator(Bebidas bebidas) {
        this.bebidas = bebidas;
    }


    @Override
    public String getDescricao() {

        return bebidas.getDescricao() + "Com Calda de Chocolate ";
    }

    @Override
    public double getPreco() {
        return bebidas.getPreco() + 2.50;
    }
}
