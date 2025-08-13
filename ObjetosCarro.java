package POO;

public class ObjetosCarro {

	public static void main(String[] args) {
		Carro carro = new Carro();
		Carro carro2 = new Carro();
		
		carro.setMarca("Nissan");
		carro.setCor("Preto");
		carro.setModelo("GTR");
		carro.setAno(2017);
		
		carro2.setMarca("Nissan");
		carro2.setCor("Branco");
		carro2.setModelo("GTR");
		carro2.setAno(2015);
		
		System.out.println("---CARRO---");
		System.out.println(carro.getMarca());
		System.out.println(carro.getCor());
		System.out.println(carro.getModelo());
		System.out.println(carro.getAno());
		System.out.println(carro.acelerar());
		
		System.out.println("---CARRO2---");
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getAno());
		System.out.println(carro2.acinarLimpador());
		

	}

}
