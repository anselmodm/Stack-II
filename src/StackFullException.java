/**
 * Exceção que se produz quando se tenta inserir um valor numa pilha que já está cheia
 */
public class StackFullException extends Exception {

    public StackFullException(String i) {

        super("Pilha cheia, sem espaço para: " + i);
    }
}
