package tarea4c2;
import matriz.GeneradorMatriz;
import algoritmosOrdenamiento.Ordenamiento;
import algoritmosBusqueda.Buscador;
//----
public class main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBA DE RENDIMIENTO (1000x1000) ---");
        int[][] matriz = GeneradorMatriz.generar(1000, 1000);
        int[] datos = GeneradorMatriz.aplanar(matriz);
        
        // Medición de tiempo para Búsqueda Secuencial (No Optimizada)
        long inicio = System.nanoTime();
        Buscador.secuencial(datos, 9999); // x
        Buscador.secuencial(datos, -9999); // -x
        long fin = System.nanoTime();
        System.out.println("Búsqueda Secuencial: " + (fin - inicio) / 1e6 + " ms");

        // Optimización: Ordenar y usar Binaria
        long inicioOrden = System.nanoTime();
        Ordenamiento.mergeSort(datos, 0, datos.length - 1);
        long finOrden = System.nanoTime();
        
        long inicioBin = System.nanoTime();
        Buscador.binaria(datos, 9999);
        Buscador.binaria(datos, -9999);
        long finBin = System.nanoTime();
        
        System.out.println("Ordenamiento Merge: " + (finOrden - inicioOrden) / 1e6 + " ms");
        System.out.println("Búsqueda Binaria (Optimizada): " + (finBin - inicioBin) / 1e6 + " ms");
        
        // Características del ordenador 
        System.out.println("\n--- Especificaciones del Sistema ---");
        System.out.println("OS: " + System.getProperty("os.name"));
        System.out.println("Arquitectura: " + System.getProperty("os.arch"));
        System.out.println("Procesadores: " + Runtime.getRuntime().availableProcessors());
    }
}