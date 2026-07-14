public class Stack {
    private String[] items;
    private int size;

    public Stack(int capacidade) {
        items = new String[capacidade];
    }

    // metodo push - adicionar um item
    public void push(String i) throws StackFullException {
        if (size == items.length) {

            throw  new StackFullException(i);
        } else {
            items[size++] = i;
        }
    }

    //metodo pop - remover o ultimo
    public String pop() throws StackEmptyException {
        if (size == 0) {

            throw new StackEmptyException();

        }


        String ultimo = items[size - 1];
        items[size - 1] = null;
        size--;

        return ultimo;

    }

    //listar os itens

    public void listar() throws StackEmptyException {
        if (size == 0) {
            throw new StackEmptyException();

        }
        System.out.println("Lista dos itens:");
        for (int i = 0; i < size; i++) {
            System.out.println(items[i]);
        }

    }
}
