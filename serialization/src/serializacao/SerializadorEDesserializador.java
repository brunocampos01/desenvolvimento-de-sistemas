package serializacao;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SerializadorEDesserializador {
	private final Path arquivo;

	public SerializadorEDesserializador(Path arquivo) {
		this.arquivo = arquivo;
	}

	// grava os personagens no arquivo (cria ou sobrescreve)
	public void serializar(List<Personagem> personagens) throws IOException {
		try (OutputStream fileStream = Files.newOutputStream(arquivo);
				ObjectOutputStream gravador = new ObjectOutputStream(fileStream)) {
			gravador.writeInt(personagens.size());
			for (Personagem personagem : personagens) {
				gravador.writeObject(personagem);
			}
		}
	}

	// lê os personagens do arquivo; lança NoSuchFileException se ele não existir
	public List<Personagem> desserializar() throws IOException, ClassNotFoundException {
		try (InputStream fileStream = Files.newInputStream(arquivo);
				ObjectInputStream leitor = new ObjectInputStream(fileStream)) {
			int quantidade = leitor.readInt();
			List<Personagem> personagens = new ArrayList<>(quantidade);
			for (int i = 0; i < quantidade; i++) {
				personagens.add((Personagem) leitor.readObject());
			}
			return personagens;
		}
	}

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		SerializadorEDesserializador serializador = new SerializadorEDesserializador(Paths.get("personagens.ser"));

		List<Personagem> originais = new ArrayList<>();
		originais.add(new Personagem("Lia", "Guerreira", 20, 150.0));
		originais.add(new Personagem("Tor", "Mago", 50, 90.5));

		serializador.serializar(originais);
		System.out.println("Serializados: " + originais);

		List<Personagem> lidos = serializador.desserializar();
		System.out.println("Desserializados: " + lidos);
	}
}
