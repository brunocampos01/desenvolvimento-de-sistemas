package serializacao;

import java.io.Serializable;

public class Personagem implements Serializable {
	// versão da classe: deve mudar se os campos mudarem de forma incompatível
	private static final long serialVersionUID = 1L;

	private String nome;
	private String classe;
	private int nivel;
	private double vida;

	public Personagem(String nome, String classe, int nivel, double vida) {
		this.nome = nome;
		this.classe = classe;
		this.nivel = nivel;
		this.vida = vida;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getClasse() {
		return classe;
	}

	public void setClasse(String classe) {
		this.classe = classe;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public double getVida() {
		return vida;
	}

	public void setVida(double vida) {
		this.vida = vida;
	}

	@Override
	public String toString() {
		return String.format("Personagem[nome=%s, classe=%s, nivel=%d, vida=%.1f]", nome, classe, nivel, vida);
	}
}
