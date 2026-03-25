import Bebidas.*;
import Decoradores.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Bebidas cafe= new Cafe();
        Bebidas cafecomleite= new LeiteExtraDecorator(cafe);
        System.out.println(cafecomleite.getDescricao());
        System.out.println("Preço R$: " + cafecomleite.getPreco() + "\n");

        Bebidas capuccino= new Capuccino();
        Bebidas capuccinoCC= new ChantillyDecorator(new CanelaDecorator(capuccino));
        System.out.println(capuccinoCC.getDescricao());
        System.out.println("Preço R$: " + capuccinoCC.getPreco()+ "\n");

        Bebidas chocolateQuente= new ChocolateQuente();
        Bebidas chocolateQuente1= new LeiteExtraDecorator(new ChantillyDecorator(new CanelaDecorator(chocolateQuente)));
        System.out.println(chocolateQuente1.getDescricao()+ "\n");
        System.out.println("Preço  R$: " + chocolateQuente1.getPreco());
    }
}