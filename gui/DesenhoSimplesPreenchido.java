import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class DesenhoSimplesPreenchido extends JPanel {
	private static final long serialVersionUID = 1L;

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		// desenha o rosto
		g.setColor(Color.RED);
		g.fillOval(10, 10, 200, 200);

		// desenha os olhos
		g.setColor(Color.BLACK);
		g.fillOval(55, 65, 30, 30);
		g.fillOval(135, 65, 30, 30);
	}
}
