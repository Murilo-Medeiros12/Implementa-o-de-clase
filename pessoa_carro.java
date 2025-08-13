package projeto_LPA.implementação_de_classe;

public class pessoa_carro {

	public static void main(String[] args) {
		Classe_carro pessoa = new Classe_carro ();
		Classe_carro pessoa1= new Classe_carro ();
		
		pessoa.setCor("laranja");
		pessoa.setPlaca("sul1a76");
		pessoa.setModelo("punto");
		pessoa.setCidade("Itapeva");
		
		pessoa1.setCor("branco");
		pessoa1.setPlaca("ekp2e48");
		pessoa1.setModelo("Corola");
		pessoa1.setCidade("Uberlandia");
		
		System.out.println("----carro1-----");
		System.out.println(pessoa.getCor());
		System.out.println(pessoa.getPlaca());
		System.out.println(pessoa.getModelo());
		System.out.println(pessoa.getCidade());
		System.out.println(pessoa.acelerar());
		
		System.out.println("----------carro2------");
		System.out.println(pessoa1.getCor());
		System.out.println(pessoa1.getPlaca());
		System.out.println(pessoa1.getModelo());
		System.out.println(pessoa1.getCidade());
		System.out.println(pessoa1.acionarLimpador());
	}

}
