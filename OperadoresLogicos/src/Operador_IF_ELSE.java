
public class Operador_IF_ELSE {

	// FUNCIONA SE E SE NAO... SE ACONTECE ALGO FAÇA, SE NAO FAÇA AO CONTRARIO
	public static void main(String[] args) {

		int numero = 10;

		// Se numero for menor ou igual a 10
		if (numero < 10) {
			numero++; // acrescenta 1
		} else { // se nao

			numero--; // dimiunui -1
		}

		System.out.println(numero);
	}
}
