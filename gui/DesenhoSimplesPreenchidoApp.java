import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class DesenhoSimplesPreenchidoApp {
	public static void main(String[] args) {
		// Swing deve ser criado e alterado na Event Dispatch Thread (EDT)
		SwingUtilities.invokeLater(() -> {
			DesenhoSimplesPreenchido painelDeDesenho = new DesenhoSimplesPreenchido();

			JFrame frame = new JFrame("Desenho preenchido");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.add(painelDeDesenho);
			frame.setSize(230, 250);

			// só exibe depois de montar o frame
			frame.setVisible(true);
		});
	}
}
