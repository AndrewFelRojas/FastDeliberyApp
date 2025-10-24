package Exception;

/**clase que  crea la excepcion personalizada InvalidProductDataException
 * Si el precio base o la cantidad son negativos.
 * @author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class InvalidProductDataException extends Exception {
	/**
	 * constructor de la clase que crea el mensaje de excepcion.
	 * @param mensaje
	 */
	public InvalidProductDataException(String mensaje) {
		super(mensaje);
	}
}
