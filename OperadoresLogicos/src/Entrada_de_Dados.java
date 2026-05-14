import javax.swing.JOptionPane;

public class Entrada_de_Dados {

	public static void main(String[] args) {

		//// buscando o resultado do valor de uma aritmetica e verificando se o numero é
		//// impar ou par

String valor01 = JOptionPane.showInputDialog("Informe o 1º número");
		String valor02 = JOptionPane.showInputDialog("Informe o 1º número");

		double numero1 = Double.parseDouble(valor01);
		double numero2 = Double.parseDouble(valor02);

		if (numero2 == 0) {
			JOptionPane.showInternalMessageDialog(null, "Não é possível dividir por 0! ");

		} else {

			double resultado = numero1 / numero2;

			JOptionPane.showInternalMessageDialog(null, "O resultado da divisão : " + resultado);

		}

	}
}
