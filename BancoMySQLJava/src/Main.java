import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

        // Dados de conexão
        String url = "jdbc:mysql://localhost:3306/escola";
        String usuario = "root";
        String senha = " ";

        try {
            // Estabelece conexão
            Connection conexao = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexão realizada com sucesso!");

            // Cria comando SQL
            Statement stmt = conexao.createStatement();

            // Executa consulta
            ResultSet rs = stmt.executeQuery("SELECT * FROM alunos");

            // Processa resultados
            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                System.out.println("ID: " + id + ", Nome: " + nome + ", Email: " + email);
            }

            // Fecha conexão
            conexao.close();

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}