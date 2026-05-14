
public class Divisoes_Mod {

	public static void main(String[] args) {

		/*
		 * Divsao com mod retorna o resto de uma divisão;
		 * 
		 * vamos brincar de achar o par o impar, usando estrutura de for
		 */

		for (int numero = 1; numero <= 10; numero++) {

			if (numero % 2 == 0) {
				System.out.println("Esse Número é par = " + numero);
			} else {

				System.out.println("Esse número é impar = " + numero);
			}

			System.out.println("---");
		}

	}

}
