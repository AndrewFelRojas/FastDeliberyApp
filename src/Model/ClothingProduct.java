package Model;

/**Clase que representa los productos de ropa en la aplicacion.
 *hereda atributos y metodos de la superclase {@link Product}
 *@author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class ClothingProduct extends Product {
	private int size;
	/**
	 * constructor de la clase que crea un producto de ropa con los datos.
	 * @param name
	 * @param basePrice
	 * @param quantity
	 * @param size
	 */
	public ClothingProduct(String name, double basePrice, int quantity, int size) {
		super(name, basePrice, quantity);
		this.size = size;
	}
	@Override
	public double calculateTotalPrice() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
