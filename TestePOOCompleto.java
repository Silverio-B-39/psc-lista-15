package Lista15;

import java.util.ArrayList;
import java.util.List;

public class TestePOOCompleto {
	public static void main(String[] args) {

		Filme filme1 = new Filme("O Poderoso Chefão", 1972, 175, "Francis Ford Coppola");
		Musica musica1 = new Musica("Bohemian Rhapsody", 1975, 5.55, "Queen");

		System.out.println("=== TESTE 1 - POLIMORFISMO (Classe Abstrata) ===");
		List<ItemMidia> midias = new ArrayList<>();
		midias.add(filme1);
		midias.add(musica1);

		for (ItemMidia midia : midias) {
			midia.reproduzir();
		}

		System.out.println("\n=== TESTE 2 - POLIMORFISMO (Interface) ===");
		Avaliavel avaliacao;

		avaliacao = filme1;
		avaliacao.receberAvaliacao(5);

		avaliacao = musica1;
		avaliacao.receberAvaliacao(4);

		System.out.println("\n=== TESTE 3 - ENCAPSULAMENTO ===");
		System.out.println("Tentando definir duração negativa:");
		filme1.setDuracao(-10);
		System.out.println("Duração atual do filme: " + filme1.getDuracao() + " minutos");

		System.out.println("\nDefinindo duração positiva:");
		filme1.setDuracao(180);
		System.out.println("Nova duração do filme: " + filme1.getDuracao() + " minutos");
	}
}