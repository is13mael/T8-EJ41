public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce la altura del triángulo: ");
        int altura = Integer.parseInt(System.console().readLine());

        Funciones.Relleno(altura, '*');
    }
}
