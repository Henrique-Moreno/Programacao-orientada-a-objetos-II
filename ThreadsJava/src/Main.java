public class Main {

    public static void main(String[] args) {

        // Criação das tarefas
        ThreadNumeros tarefaNumeros = new ThreadNumeros();
        ThreadMensagens tarefaMensagens = new ThreadMensagens();

        // Criação das threads
        Thread thread1 = new Thread(tarefaNumeros);
        Thread thread2 = new Thread(tarefaMensagens);

        // Início das threads (execução simultânea)
        thread1.start();
        thread2.start();
    }
}