public class ThreadNumeros implements Runnable {

    @Override
    public void run() {
        // Exibe números de 1 a 10 com intervalo de 1 segundo
        for (int i = 1; i <= 10; i++) {
            System.out.println("Número: " + i);

            try {
                Thread.sleep(1000); // 1 segundo
            } catch (InterruptedException e) {
                System.out.println("Thread interrompida");
            }
        }
    }
}