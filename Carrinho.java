package projeto_LPA.implementação_de_classe;

public class Carrinho {

	String cor;
	String funcao;
	int peco;
	String adicional;
	String marca;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getFuncao() {
		return funcao;
	}

	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}

	public int getPeco() {
		return peco;
	}

	public void setPeco(int peco) {
		this.peco = peco;
	}

	public String getAdicional() {
		return adicional;
	}

	public void setAdicional(String adicional) {
		this.adicional = adicional;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String abrirPorta () {
		return "Abrir a pota";
	}
	public String empurrarCarrinho() {
		return "Empurrar carrinho";
	}
	public int kmh () {
		return 50;
	}
	public String gardarCarrinho () {
		return "gardar o carrinho";
	}
}
