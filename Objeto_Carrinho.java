package projeto_LPA.implementação_de_classe;

public class Objeto_Carrinho {

	public static void main(String[] args) {
		Carrinho objeto1 = new Carrinho();
		
		objeto1.setCor ("Cinza");
		objeto1.setFuncao("gardar e levar computadores");
		objeto1.setMarca("TES");
		objeto1.setPeco(70);
		objeto1.setAdicional("tem rodas");
		
		System.out.println("-------Carrinho------");
		System.out.println(objeto1.getCor());
		System.out.println(objeto1.getFuncao());
		System.out.println(objeto1.getMarca());
		System.out.println(objeto1.getPeco());
		System.out.println(objeto1.getAdicional());
		System.out.println(objeto1.abrirPorta());
		System.out.println(objeto1.gardarCarrinho());
		System.out.println(objeto1.empurrarCarrinho());
		System.out.println(objeto1.kmh());
	}

}
