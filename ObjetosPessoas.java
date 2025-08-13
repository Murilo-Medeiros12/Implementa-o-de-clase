package projeto_LPA.implementação_de_classe;

public class ObjetosPessoas {

	public static void main(String[] args) {
		
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		
		pessoa1.setNome("tom cruze");
		pessoa1.setIdade(40);
		pessoa1.setEndereco("California, USA");
		pessoa1.setProfissao("Ator");
		pessoa1.setRG("486.789.123.");
		pessoa1.setCPF("463.928.479-12");
		
		pessoa2.setNome("messi");
		pessoa2.setIdade(35);
		pessoa2.setEndereco("miami,USA");
		pessoa2.setProfissao("Jogador de futebol");
		pessoa2.setRG("147.555.777");
		pessoa2.setCPF("484.584.584-90");
		
		System.out.println("------OBJETO 01-----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getRG());
		System.out.println(pessoa1.getCPF());
		
		System.out.println("-------Objeto 02-------");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getRG());
		System.out.println(pessoa2.getCPF());
	}

}
