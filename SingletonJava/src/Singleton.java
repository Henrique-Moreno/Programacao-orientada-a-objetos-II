public class Singleton {

    // Instância única estática
    private static Singleton instancia;

    // Construtor privado
    private Singleton() {
        System.out.println("Instância Singleton criada!");
    }

    // Método público para acessar a instância
    public static Singleton getInstance() {
        if (instancia == null) {
            instancia = new Singleton();
        }
        return instancia;
    }

    // Método para exibir msg
    public void exibirMensagem() {
        System.out.println("Usando a instância Singleton.");
    }
}