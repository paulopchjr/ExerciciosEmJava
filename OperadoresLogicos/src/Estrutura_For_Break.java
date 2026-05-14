
public class Estrutura_For_Break {

	public static void main(String[] args) {

		// For com break, ele faz a varredura e para se a condição for verdadeira.

		int nascimento = 1990;
		for (int ano = 0; ano < 2026; ano++) {

			// aqui pega o ano atual e subtrai com ano de nascimento 
			// Se o o resultado for igual a 18 ele entra nessa condição
			if ((ano - nascimento) == 18) { 

				System.out.println("Achamos o ano de " + ano);

				break;
			}

		}
	}
}
