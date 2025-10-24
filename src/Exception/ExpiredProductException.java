package Exception;
/**clase que  crea la excepcion personalizada ExpiredProductException cuando
 * el producto expiro
 * @author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class ExpiredProductException extends Exception {
	/**
	 * constructor de la clase que crea el mensaje de excepcion.
	 * @param mensaje
	 */
	public ExpiredProductException(String mensaje) {
		super(mensaje);
	}

}
