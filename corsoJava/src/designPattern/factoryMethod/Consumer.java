package designPattern.factoryMethod;

public class Consumer {

	public static void main(String[] args) {
		// chiedo alla factory di produrre un prodotto concreto,senza chiamare il costruttore
		Prodotto product = FactoryProdotto.getProdotto("designPattern.factory.Zaino");
		System.out.println(product);
		System.out.println(product.getPrezzo());

	}

}
