import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class RetanguloEOvaisApp {

	private static final String MENU = "1 = retângulos\n"
			+ "2 = ovais\n"
			+ "3 = círculos concêntricos\n"
			+ "4 = espiral quadrada";

	public static void main(String[] args) {
		Integer escolha = lerEscolha();
		if (escolha == null) {
			return; // usuário cancelou
		}

		// Swing deve ser criado e alterado na Event Dispatch Thread (EDT)
		SwingUtilities.invokeLater(() -> {
			RetanguloEOvais painel = new RetanguloEOvais(escolha);

			JFrame frame = new JFrame("Retângulos e ovais");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.add(painel);
			frame.setSize(400, 400);

			// só exibe depois de montar o frame
			frame.setVisible(true);
		});
	}

	// pede uma opção até ser válida; retorna null se o usuário cancelar
	private static Integer lerEscolha() {
		while (true) {
			String input = JOptionPane.showInputDialog(null, MENU);
			if (input == null) {
				return null;
			}
			try {
				int valor = Integer.parseInt(input.trim());
				if (valor >= RetanguloEOvais.RETANGULOS && valor <= RetanguloEOvais.ESPIRAL_QUADRADA) {
					return valor;
				}
			} catch (NumberFormatException e) {
				// entrada não numérica: cai na mensagem abaixo
			}
			JOptionPane.showMessageDialog(null, "Opção inválida. Digite um número de 1 a 4.");
		}
	}
}
