import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class DesenhoSimplesApp {
	public static void main(String[] args) {
		// Swing deve ser criado e alterado na Event Dispatch Thread (EDT)
		SwingUtilities.invokeLater(() -> {
			// painel que contém o desenho
			DesenhoSimples painel = new DesenhoSimples();

			JFrame aplicacao = new JFrame("Desenho simples");
			aplicacao.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			aplicacao.add(painel);
			aplicacao.setSize(250, 250);

			// só exibe depois de montar o frame
			aplicacao.setVisible(true);
		});
	}
}
