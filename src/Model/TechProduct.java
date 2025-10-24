package Model;

/**Clase que representa los productos de tecnologia en la aplicacion.
 *hereda atributos y metodos de la superclase {@link Product}
 *@author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class TechProduct extends Product {
	private int warrantymonths;
	/**
	 * constructor de la clase que crea un producto de tecnología con los datos.
	 * @param name
	 * @param basePrice
	 * @param quantity
	 * @param warrantymonths
	 */
	public TechProduct(String name, double basePrice, int quantity, int warrantymonths) {
		super(name, basePrice, quantity);
		this.warrantymonths = warrantymonths;
	}

	/**
	 *metodo que calcula el precio total de los productos de tecnologia aplicando un descuento
	 *@returns Precio
	 */
	@Override
	public double calculateTotalPrice() {
	}
}
