package Exception;
/**clase que  crea la excepcion personalizada InvalidWarrantyException cuando
 * la garantia del producto es invalida.
 * @author Andres Felipe Rojas
 * @version 1.0
 * @since 2025
 */
public class InvalidWarrantyException extends Exception {
	/**constructor de la clase que crea un mensaje de excepcion.
	 * @param mensaje
	 */
	public InvalidWarrantyException(String mensaje) {
		super(mensaje);
}
}
