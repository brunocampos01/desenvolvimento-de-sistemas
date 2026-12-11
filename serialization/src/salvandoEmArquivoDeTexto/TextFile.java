package salvandoEmArquivoDeTexto;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TextFile {
	private final Path arquivo;

	public TextFile() {
		this(Paths.get("arquivoDeTexto.txt"));
	}

	public TextFile(Path arquivo) {
		this.arquivo = arquivo;
	}

	public void writeFile() {
		// try-with-resources fecha o arquivo mesmo se ocorrer uma exception.
		// O BufferedWriter junta as escritas em memória e grava no disco em blocos.
		try (BufferedWriter bufferDeEscrita = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
			bufferDeEscrita.write("primeira linha");
			bufferDeEscrita.newLine();
			bufferDeEscrita.write("segunda linha");
			bufferDeEscrita.newLine();
			System.out.println("gravado em " + arquivo.toAbsolutePath());
		} catch (IOException e) {
			System.err.println("Erro ao gravar o arquivo: " + e.getMessage());
		}
	}

	public void readFile() {
		// o BufferedReader lê o arquivo em blocos e permite ler linha a linha
		try (BufferedReader bufferDeLeitura = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
			String line;
			while ((line = bufferDeLeitura.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.err.println("Erro ao ler o arquivo: " + e.getMessage());
		}
	}
}
