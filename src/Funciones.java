public class Funciones {
    public static void linea(char caracter, int repeticiones){
        for(int i = 0; i < repeticiones; i++){
            System.out.print(caracter);
        }
        System.out.println();
    }

    public static void Relleno(int altura, char caracter){
        for(int i = altura; i >= 1; i--){
            linea(caracter, i);
        }
    }
}
