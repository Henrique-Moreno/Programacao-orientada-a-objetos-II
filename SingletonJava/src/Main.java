public class Main {

    public static void main(String[] args) {

        // Chamando o Singleton duas vezes

        // Obtém a primeira referência à instância Singleton
        Singleton singleton1 = Singleton.getInstance();

        // Obtém a segunda referência — não deve criar uma nova instância
        Singleton singleton2 = Singleton.getInstance();

        // Verificar se são a mesma instância
        if (singleton1 == singleton2) {
            System.out.println("As duas referências são iguais mesma instância.");
        } else {
            System.out.println("As instâncias são diferentes.");
        }

        // Uso prático
        singleton1.exibirMensagem();
        singleton2.exibirMensagem();
    }
}