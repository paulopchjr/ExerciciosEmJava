import java.util.Scanner;

public class Switch_Case {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		System.out.println("Escolha um número de 1 a 10");

		int numero = entrada.nextInt();

		switch (numero) {

		case 1:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 2:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 3:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 4:
			System.out.println("O número escolhido foi " + numero);
			break;

		case 5:
			System.out.println("O número escolhido foi " + numero);
			break;
			
		case  6:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 7:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 8:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 9:
			System.out.println("O número escolhido foi " + numero);
			break;
		case 10:
			System.out.println("O número escolhido foi " + numero);
			break;
		default:
			throw new IllegalArgumentException("Você não digitou o número entre 1 a 10 , você digitou: " + numero);
		}

	}

}
