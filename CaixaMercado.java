package executavel;

public class CaixaMercado {

	public static void main(String[] args) {
		System.out.println("Bem-vindo!");
		System.out.println("Produtos disponiveis:\nSuco R$5.50\nBiscoito R$4.80\nChocolate R$3.99");
		System.out.println("Pagamento em:\nDinheiro tecle 1\nCheque tecle 2\nCartao tecle 3");
		Mercado Conta = new Mercado(15, 40, 8, 5);
		Conta.exibirInformacoes();
		Conta.setBiscoitoC(60);  
		Conta.setChocolateC(120);
		Conta.setSucoC(-90); //impedir que apareçam valores negativos
		Conta.exibirInformacoes();
		
	}

}
