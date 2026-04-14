import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public Main() {
        configurarJanela();
        adicionarComponentes();
    }

    // Configurações da janela
    private void configurarJanela() {
        setTitle("Interface Gráfica");
        setSize(400, 200); // janela de 400x200 pixels
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null); // Centraliza na tela
    }

    // Criação e adição dos componentes
    private void adicionarComponentes() {

        // JComboBox com opções
        String[] opcoes = {"Opção 1", "Opção 2", "Opção 3"};
        JComboBox<String> comboBox = new JComboBox<>(opcoes);
        add(comboBox);

        // JCheckBox (desmarcado por padrão)
        JCheckBox checkBox = new JCheckBox("Aceito");
        add(checkBox);

        // Campo de texto
        JTextField textField = new JTextField(15);
        add(textField);

        // Botões
        JButton btnSalvar = new JButton("Salvar");
        JButton btnSair = new JButton("Sair");

        add(btnSalvar);
        add(btnSair);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main tela = new Main();
            tela.setVisible(true);
        });
    }
}