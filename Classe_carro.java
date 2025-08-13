package projeto_LPA.implementação_de_classe;

public class Classe_carro {
	String cor;
	String placa;
	String modelo;
	String cidade;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String acelerar () {
		return "acelerando";
	}
	public String estacionar() {
		return "Estacionar";
	}
	public String acionarLimpador() {
		return "Limpador ligado";
	}
	public int acionarTurbo() {
		return 125;
	}
}