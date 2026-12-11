import java.awt.Graphics;
import javax.swing.JPanel;

public class RetanguloEOvais extends JPanel {
	private static final long serialVersionUID = 1L;

	public static final int RETANGULOS = 1;
	public static final int OVAIS = 2;
	public static final int CIRCULOS_CONCENTRICOS = 3;
	public static final int ESPIRAL_QUADRADA = 4;

	private final int escolha;

	public RetanguloEOvais(int escolha) {
		if (escolha < RETANGULOS || escolha > ESPIRAL_QUADRADA) {
			throw new IllegalArgumentException("Escolha inválida: " + escolha);
		}
		this.escolha = escolha;
	}

	// método chamado pelo Swing para desenhar o painel
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		int height = getHeight();
		int width = getWidth();

		for (int i = 0; i < 15; i++) {
			switch (escolha) {
			case RETANGULOS:
				g.drawRect(10 + i * 10, 10 + i * 10, 50 + i * 10, 50 + i * 10);
				break;

			case OVAIS:
				g.drawOval(10 + i * 10, 10 + i * 10, 50 + i * 10, 50 + i * 10);
				break;

			case CIRCULOS_CONCENTRICOS:
				g.drawOval(width / 2 - 10 * i, height / 2 - 10 * i, 20 * i, 20 * i);
				break;

			case ESPIRAL_QUADRADA:
				g.drawLine(width / 2 + 10 * i, height / 2 - 10 * i, width / 2 + 10 * i, height / 2 + 10 * (i + 1));
				g.drawLine(width / 2 + 10 * i, height / 2 + 10 * (i + 1), width / 2 - 10 * (i + 1), height / 2 + 10 * (i + 1));
				g.drawLine(width / 2 - 10 * (i + 1), height / 2 + 10 * (i + 1), width / 2 - 10 * (i + 1), height / 2 - 10 * (i + 1));
				g.drawLine(width / 2 - 10 * (i + 1), height / 2 - 10 * (i + 1), width / 2 + 10 * (i + 1), height / 2 - 10 * (i + 1));
				break;

			default:
				break;
			}
		}
	}
}
