package br.com.alura.minhasmusicas.modelos;

public class Audio {
	
	private String titulo;
	private int duracaoEmMinutos;
	private int totalReproducoes;
	private int curtidas;
	private int classificacao;
	
	//getters and setters
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public int getDuracaoEmMinutos() {
		return duracaoEmMinutos;
	}
	
	public int getTotalReproducoes() {
		return totalReproducoes;
	}
	
	public int getCurtidas() {
		return curtidas;
	}

	public int getClassificacao() {
		return classificacao;
	}
	
	//Metodos
	
	public void curte() {
		this.curtidas ++;
	}
	public void reproduz() {
		this.totalReproducoes ++;
	}
	
	
	

}
