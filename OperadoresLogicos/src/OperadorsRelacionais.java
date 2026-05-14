import javax.swing.JOptionPane;

public class OperadorsRelacionais {

	public static void main(String[] args) {

		String numeroUm = JOptionPane.showInputDialog(null, "Informe o primeiro Numero");
		String  numeroDois = JOptionPane.showInputDialog(null, "Informe o segundo Numero");

		System.out.println(" O informe o primeiro numero");
		System.out.println("Informe o segundo numero");

		int numeroA = Integer.parseInt(numeroUm);
		int numeroB = Integer.parseInt(numeroDois);

		if (numeroA > numeroB) {

			System.out.println("O " + numeroA + " é maior que o " + numeroB);
		}

		if (numeroA < numeroB) {

			System.out.println("O " + numeroA + " é menor que o " + numeroB);
		}

		if (numeroA == numeroB) {

			System.out.println("O " + numeroA + " é igual  " + numeroB);
		}
		
		
		
		

	}

}
