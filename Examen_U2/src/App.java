public class App {
    public static void main(String[] args) throws Exception {
       BubbleSort bubble = new BubbleSort();

       int[][] miArreglo = { {10, 21, 3, 12}, {42, 51, 6, 10}, {12, 21, 30, 2}, {4, 51, 60, 10} };
        for (int i = 0; i < miArreglo.length; i++) { // Recorre las filas
            for (int j = 0; j < miArreglo[i].length; j++) { // Recorre las columnas de la fila actual
            System.out.print(miArreglo[i][j] + " ");
        }
        System.out.println(); // Nueva línea después de cada fila
        }

        System.out.println();

        for (int i = 0; i < miArreglo.length; i++) { // Recorre las filas
            for (int j = 0; j < miArreglo[i].length; j++) { // Recorre las columnas de la fila actual
            }
            bubble.sort(miArreglo[i]);
        }
    }
}