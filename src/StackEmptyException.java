/**
 * Exceção que se produz quando se tenta obter um valor de uma pilha que já está vazia
 */
public class StackEmptyException extends Exception {

    public StackEmptyException() {

        super("A pilha está vazia");
    }
}
