package contarpares;

public class ContadorPares {

	public static void main(String[] args) {
		mostrarCantidadPares(100);
	}

	/**
	 * @param n TODO
	 * @return TODO
	 * 
	 */
	private static int mostrarCantidadPares(int n) {
		int contadorPares = 0;
		for (int i = 0; i <= n; i++) {
			if (i % 2 == 0)
				contadorPares++;
		}
		return contadorPares;
	}

}
