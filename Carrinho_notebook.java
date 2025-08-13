package POO;

public class Carrinho_notebook {
	String cor;
	Double tamanho;
	String marca;
	int nivelDtranca;
	
	public String getCor() {
		return cor;
	}
	
	public void setCor(String cor) {
		this.cor = cor;
	}
	
	public Double getTamanho() {
		return tamanho;
	}
	
	public void setTamanho(Double tamanho) {
		this.tamanho = tamanho;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public int getNivelDtranca() {
		return nivelDtranca;
	}
	
	public void setNivelDtranca(int nivelDtranca) {
		this.nivelDtranca = nivelDtranca;
	}
	
	public String virarDireita() {
		return "Virar para direita";
	}
	
	public String virarEsquerda() {
		return "Virar para esquerda";
	}
	
	public int velocidadeKm() {
		return 5;
	}
	public String abrirPorta() {
		return "Abrindo a porta";
	}

}
