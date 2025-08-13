package POO;

public class ObjetoCarrinho {

	public static void main(String[] args) {
		Carrinho_notebook carrinho = new Carrinho_notebook();
		
		carrinho.setCor("Cinza");
		carrinho.setMarca("TES");
		carrinho.setNivelDtranca(5);
		carrinho.setTamanho(1.5);
		
		System.out.println("----CARRINHO----");
		System.out.println(carrinho.getCor());
		System.out.println(carrinho.getMarca());
		System.out.println(carrinho.getNivelDtranca());
		System.out.println(carrinho.getTamanho());

	}

}
