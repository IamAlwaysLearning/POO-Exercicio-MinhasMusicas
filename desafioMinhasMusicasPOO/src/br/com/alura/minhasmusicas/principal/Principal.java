package br.com.alura.minhasmusicas.principal;
import br.com.alura.minhasmusicas.modelos.*;

public class Principal {
	public static void main(String[] args) {
		
		Musica minhaMusica = new Musica();
		
		minhaMusica.setTitulo("Numb");
		minhaMusica.setArtista("Linkin Park");
		
		for(int i = 0; i<=100; i ++) {
			minhaMusica.reproduz();
		}
		
		for(int i = 0; i<=50; i ++) {
			minhaMusica.curte();
		}
		
		Podcast meuPod = new Podcast();
		
		meuPod.setTitulo("Podpah");
		meuPod.setHost("Igão e Mítico");
		
		for(int i = 0; i<=80; i ++) {
			meuPod.reproduz();
		}
		
		for(int i = 0; i<=30; i ++) {
			meuPod.curte();
		}
		
		MinhasPreferidas preferidas = new MinhasPreferidas();
		
		preferidas.inclui(minhaMusica);
		preferidas.inclui(meuPod);
	}
}
