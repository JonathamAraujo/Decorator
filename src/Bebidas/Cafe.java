package Bebidas;

public class Cafe implements Bebidas {

    @Override
    public String getDescricao() {
        return "Bebida: Café ";
    }

    @Override
    public double getPreco() {
        return 5.00;
    }
}
