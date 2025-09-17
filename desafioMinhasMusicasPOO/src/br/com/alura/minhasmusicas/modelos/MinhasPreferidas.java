package br.com.alura.minhasmusicas.modelos;

public class MinhasPreferidas {

	public void inclui(Audio audio) {
		if (audio.getClassificacao() >= 9) {
			System.out.println("A mídia " + audio.getTitulo() + " é considerado sucesso absoluto e preferido por muitos!");
		} else {
			System.out.println(audio.getTitulo() + " vale a pena dar uma olhada");
		}
	}
}
