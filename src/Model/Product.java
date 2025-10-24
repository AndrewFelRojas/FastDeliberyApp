package Model;

import Exception.*;

/**
 * clase abstracta que representa un producto en la app.
 * @author andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public abstract class Product {
	protected String name;
	protected double basePrice;
	protected int quantity;
	/**
	 * constructor de la clase que crea un producto con los datos abstractos.
	 * @param name
	 * @param basePrice
	 * @param quantity //stock
	 */
	public Product(String name, double basePrice, int quantity) {
		super();
		this.name = name;
		this.basePrice = basePrice;
		this.quantity = quantity;
	}
	//getters y setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	/**
	 * metodo abstracto que calcula el presio total de el/los productos añadidos
	 */
	public abstract double calculateTotalPrice();
	/**
	 * metodo abstracto que muestra la informacion del producto
	 */
	public void showInfo() {
		 System.out.println("Product information|name :" + name + ", base price: " + basePrice + ", quantity: "+quantity);
	}
	
	/**
	 * metodo que valida si el precio o cantidad de un producto son negativos y
	 * lanza la excepcion de la clase {@link InvalidProductDataException}.
	 * valida si el produtco esta expirado y lanza la excepcion de la clase {@linkExpiredProductException}.
	 * Valida si el producto tiene la talla correcta(S,M,LXL) y lanza la excepcion de la clase {@links InvalidSizeException}
	 * @throws InvalidProductDataException
	 * @throws ExpiredProductException
	 * @throws InvalidSizeException
	 */
	public void ValidateProduct() throws InvalidProductDataException, ExpiredProductException,InvalidSizeException {
        if ((this.basePrice > 0) || (this.quantity > 0)) {
            throw new InvalidProductDataException("presio o cantidad inválidas para el producto: " + name);
        }
	}
}
