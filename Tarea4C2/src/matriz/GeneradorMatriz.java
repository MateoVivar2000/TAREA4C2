package matriz;

import java.util.Random;

public class GeneradorMatriz {
	public static int[][] generar(int filas, int columnas) {
		int[][] matriz = new int[filas][columnas];
		Random rnd = new Random();
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				matriz[i][j] = rnd.nextInt(10001) - 5000;
			}
		}
		return matriz;
	}

	public static int[] aplanar(int[][] matriz) {
		int filas = matriz.length;
		int cols = matriz[0].length;
		int[] arreglo = new int[filas * cols];
		int k = 0;
		for (int[] fila : matriz) {
			for (int num : fila) {
				arreglo[k++] = num;
			}
		}
		return arreglo;
	}
}
