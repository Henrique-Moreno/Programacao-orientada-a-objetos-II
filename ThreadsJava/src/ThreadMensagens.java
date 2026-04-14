public class ThreadMensagens implements Runnable {

    @Override
    public void run() {
        // Exibe mensagens a cada 2 segundos
        for (int i = 1; i <= 5; i++) {
            System.out.println("Mensagem: Executando thread de mensagens...");

            try {
                Thread.sleep(2000); // 2 segundos
            } catch (InterruptedException e) {
                System.out.println("Thread interrompida");
            }
        }
    }
}
