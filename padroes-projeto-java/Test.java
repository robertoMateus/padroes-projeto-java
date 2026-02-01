

import singleton.SingletonEager;
import singleton.SingletonLazy;
import singleton.SingletonLazyHolder;
import strategy.ComportamentoDefensivo;
import strategy.ComportamentoNormal;
import strategy.Robo;
import facade.Facade;

public class Test {
    public static void main(String[] args) {
        //Testes singleton
        System.out.println("Singleton Lazy");
        SingletonLazy lazy1 = SingletonLazy.getInstancia();
        SingletonLazy lazy2 = SingletonLazy.getInstancia();
        System.out.println(lazy1);
        System.out.println(lazy2);
        System.out.println(lazy1 == lazy2);

        System.out.println("\nSingleton Eager");
        SingletonEager eager1 = SingletonEager.getInstancia();
        SingletonEager eager2 = SingletonEager.getInstancia();
        System.out.println(eager1);
        System.out.println(eager2);
        System.out.println(eager1 == eager2);

        System.out.println("\nSingleton Lazy Holder");
        SingletonLazyHolder holder1 = SingletonLazyHolder.getInstancia();
        SingletonLazyHolder holder2 = SingletonLazyHolder.getInstancia();
        System.out.println(holder1);
        System.out.println(holder2);
        System.out.println(holder1 == holder2);

        //Testes strategy
        System.out.println("\nStrategy");
        Robo robo = new Robo();
        robo.setComportamento(new ComportamentoNormal());
        robo.mover();
        robo.setComportamento(new ComportamentoDefensivo());
        robo.mover();

        //Testes facade
        System.out.println("\nFacade");
        facade.Facade facade = new facade.Facade();
        facade.migrarCliente("João", "11111-111");
    }
}
