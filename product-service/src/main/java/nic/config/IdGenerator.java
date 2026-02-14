package nic.config;

public class IdGenerator {

	private static int categoryIdCounter = 0;
	private static int productIdCounter = 0;
	public static synchronized int getNextCategory() {
		categoryIdCounter++;
		return categoryIdCounter;
	}
	
	public static synchronized int getNextProduct() {
		productIdCounter++;
		return productIdCounter;
	}
}
