package POO;

public class Carro {
	String marca;
	String cor;
	String modelo;
	int ano;

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String acelerar() {
		return "Acelerando";
	}

	public String estacionar() {
		return "Estacionar";
	}

	public String acinarLimpador() {
		return "limpador ligado";
	}

	public int acionarTurbo() {
		return 125;
	}
}
