public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca la cantidad de pesetas que quiere convertir: ");
            double pesetas= Double.parseDouble(System.console().readLine());
        System.out.printf("%.0f pesetas son %.2f euros", pesetas, (pesetas/166.386));
    }
}