//@ADM_23JUN2026 Exercicio Módulo 1: JAVA. Tema 9 - Tarefa1: Stack-II - Pilhas -Excecoes

public class Main {
    public static void main(String[] args) throws StackEmptyException, StackFullException  {
        // cria a Pilha
        Stack myStack = new Stack(2);


        //  deve aceitar e guardar o item na coleção
        try {
            myStack.push("Prato fundo");
            myStack.push("Prato raso");
            myStack.push("Pires");
            myStack.listar();
        }catch (StackFullException e){
            System.err.println("[ERRO DE ENTRADA]: " + e.getMessage());
        }

        // retirar os items
        try {


            System.out.println("Primeiro item retirado: " + myStack.pop());
            System.out.println("Segundo item retirado: " + myStack.pop());
            System.out.println("Terceiro item retirado: " + myStack.pop());
            //listar o que sobrou
            myStack.listar();
        }catch (StackEmptyException e){
            System.err.println("[ERRO DE SAIDA]: " + e.getMessage());
        }finally {
            System.out.println("Finalizado com sucesso");
        }
    }
}