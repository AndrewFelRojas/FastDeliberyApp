package Exception;
/**clase que  crea la excepcion personalizada InvalidSizeException cuando
 * la talla del producto es erronea.
 * @author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class InvalidSizeException extends Exception {
	/**Constructor de la clase que crea un mensaje de excepcion.
	 * @param mensaje
	 */
	public InvalidSizeException(String mensaje) {
		super(mensaje);
	}
}
