package salvandoEmArquivoDeTexto;

public class Main {
	public static void main(String[] args) {
		TextFile arquivo = new TextFile();

		arquivo.writeFile();
		arquivo.readFile();
	}
}
