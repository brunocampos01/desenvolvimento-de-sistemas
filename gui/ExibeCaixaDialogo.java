import javax.swing.JOptionPane;

public class ExibeCaixaDialogo {
	public static void main(String[] args) {
		// lê o nome; retorna null se o usuário clicar em Cancelar
		String nome = JOptionPane.showInputDialog("Nome?");

		if (nome == null || nome.trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Nenhum nome informado.");
			return;
		}

		// cria e exibe a mensagem
		String mensagem = String.format("Welcome to the dark side of the force, %s!", nome.trim());
		JOptionPane.showMessageDialog(null, mensagem);
	}
}
