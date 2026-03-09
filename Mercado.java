package executavel;

public class Mercado {
	double sucoEstoque = 100, biscoitoEstoue = 180, chocolateEstoque = 75; //trocar pra int
	double sucoPreco = 5.50, biscoitoPreco = 4.80, chocolatePreco = 3.99;
	double valorTotalSuco, valorTotalBiscoito, valorTotalChocolate, valorTotal;
	private int sucoConsumidor;
	private int biscoitoConsumidor;
	private int chocolateConsumidor;
	private int pagamento;
	
	public Mercado(int sucoC, int biscoitoC, int chocolateC, int pagamento) {
		this.sucoConsumidor = sucoC;
		this.biscoitoConsumidor = biscoitoC;  
		this.chocolateConsumidor = chocolateC; 
		this.pagamento = pagamento;
	}

	public int getSucoC() {
		return sucoConsumidor;
	}
	public void setSucoC(int sucoC) {
		this.sucoConsumidor = sucoC;
	}
	public int getBiscoitoC() {
		return biscoitoConsumidor;
	}
	public void setBiscoitoC(int biscoitoC) {
		this.biscoitoConsumidor = biscoitoC;
	}
	public int getChocolateC() {
		return chocolateConsumidor;
	}
	public void setChocolateC(int chocolateC) {
		this.chocolateConsumidor = chocolateC;
	}
	public int getPagamento() {
		return pagamento;
	}
	public void setPagamento(int pagamento) {
		this.pagamento = pagamento;
	}

	public String suco() {
		if(this.sucoConsumidor <= sucoEstoque && this.sucoConsumidor > 0) {
			this.valorTotalSuco = this.sucoConsumidor * sucoPreco;
			return"Subtotal de "+this.sucoConsumidor+" sucos: R$"+this.valorTotalSuco;
		}else if(this.sucoConsumidor < 0) {
			this.valorTotalSuco = 0;
			return"Por favor, informe um numero positivo.";
		}else {
			this.valorTotalSuco = 0;
			return"Infelizente nao temos essa quantidade de sucos.";
		}
	}
	public String biscoito() {
		if(this.biscoitoConsumidor <= biscoitoEstoue && this.biscoitoConsumidor > 0) {
			this.valorTotalBiscoito = this.biscoitoConsumidor * biscoitoPreco;
			return"Subtotal de "+this.biscoitoConsumidor+" biscoitos: R$"+this.valorTotalBiscoito;
		}else if(this.biscoitoConsumidor < 0) {
			this.valorTotalBiscoito = 0;
			return"Por favor, informe um numero positivo.";
		}else {
			this.valorTotalBiscoito = 0;
			return"Infelizente nao temos essa quantidade de biscoitos.";
		}
	}
	public String chocolate() {
		if(this.chocolateConsumidor <= chocolateEstoque && this.chocolateConsumidor > 0) {
			this.valorTotalChocolate = this.chocolateConsumidor * chocolatePreco;
			return"Subtotal de "+this.chocolateConsumidor+" chocolates: R$"+this.valorTotalChocolate;
		}else if(this.chocolateConsumidor < 0) {
			this.valorTotalChocolate = 0;
			return"Por favor, informe um numero positivo.";
		}else {
			this.valorTotalChocolate = 0;
			return"Infelizente nao temos essa quantidade de chocolates.";
		}
	}
	public String pagamento() {
		switch(pagamento) {
		case 1:
			return"Pagamento selecionado: dinheiro.";
		case 2:
			return"Pagamento selecionado: cheque.";
		case 3:
			return"Pagamento selecionado: cartao.";
		default:
			return"Forma de pagamento selecionada nao valida.";
		}
		/*
		if(pagamento == 1) {
			return"Pagamento selecionado: dinheiro.";
		}else if(pagamento == 2) {
			return"Pagamento selecionado: cheque.";
		}else if(pagamento == 3) {
			return"Pagamento selecionado: cartao.";
		}else {
			return"Forma selecionada nao valida.";
		}
		*/
	}
	public String total() {
		this.valorTotal = this.valorTotalSuco + this.valorTotalBiscoito + this.valorTotalChocolate;
		return"Total da compra: R$"+valorTotal;
	}
	public void exibirInformacoes() {
		System.out.println(this.suco());
		System.out.println(this.biscoito());
		System.out.println(this.chocolate());
		System.out.println(this.pagamento());
		System.out.println(this.total());
	}
	
}
