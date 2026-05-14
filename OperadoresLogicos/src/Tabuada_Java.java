import javax.swing.JOptionPane;

public class Tabuada_Java {

	public static void main(String[] args) {

		int confirmacao = JOptionPane.showConfirmDialog(null, "Deseja resolver tabuáda");

		if (confirmacao == 0) {
			while (confirmacao == 0) {
				String valor = JOptionPane.showInputDialog("A tabuáda de qual número?");
				if (valor == null || valor.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Número nulo");
				} else {
					double numero = Double.parseDouble(valor.replaceAll(",", "."));

					if (numero % 1 == 0) {

						int numeroEscolhido = (int) numero;

						System.out.println("Tabúada de " + numeroEscolhido);
						for (int t = 0; t <= 10; t++) {

							JOptionPane.showMessageDialog(null, numero + " x " + t + " = " + (numeroEscolhido * t));

						}
						confirmacao = JOptionPane.showConfirmDialog(null, "Deseja fazer outra tabuáda");
					} else {

						JOptionPane.showMessageDialog(null, "O número é fracionado e não existe na tabuáda !");
					}
				}
			}

			JOptionPane.showMessageDialog(null, "Problema Resolvido !");

		} else {
			JOptionPane.showMessageDialog(null, "Saindo do Sistema !");

		}
	}
}