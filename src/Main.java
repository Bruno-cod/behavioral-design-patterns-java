public class Main {

    public static void main(String[] args) {

        Context context;

        context = new Context(new ConcreteStrategyA());
        System.out.println("Soma: " + context.executeStrategy(5, 3));

        context = new Context(new ConcreteStrategyB());
        System.out.println("Multiplicação: " + context.executeStrategy(5, 3));
    }
}