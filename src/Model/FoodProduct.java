package Model;

import java.time.LocalDate;

/**Clase que representa los productos de comida en la aplicacion.
 *hereda de la superclase {@link Product}
 *@author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class FoodProduct extends Product {	
	private LocalDate expirationDate;
	/**
	 * constructor de la clase que crea un producto de comida con los datos.
	 * @param name
	 * @param basePrice
	 * @param quantity
	 * @param expirationDate
	 */
	public FoodProduct(String name, double basePrice, int quantity, LocalDate expirationDate) {
		super(name, basePrice, quantity);
		this.expirationDate = expirationDate;
	}
	@Override
	public double calculateTotalPrice() {
		 //basePrice * quantity * 0.9
		return 0;
	}
	
}


