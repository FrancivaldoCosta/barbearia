package executavel;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import Clientes.Cliente;
import servicos.CorteCatalogo;

public class Agendar {

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Carlos Silva", "99999-1234");
        String servico1 = CorteCatalogo.corteSimples();

        // Caminho para a pasta na área de trabalho
        String pasta = "C:\\Users\\franc\\OneDrive\\DEV\\testeBarbearia";
        String arquivo = "agendamentos.txt";

        // Cria a pasta, se não existir
        criarPasta(pasta);

        // Salva o agendamento
        salvarEmArquivo(pasta + "\\" + arquivo, cliente1, servico1);
    }

    public static void criarPasta(String caminhoPasta) {
        File pasta = new File(caminhoPasta);
        if (!pasta.exists()) {
            if (pasta.mkdirs()) {
                System.out.println("📁 Pasta criada: " + caminhoPasta);
            } else {
                System.out.println("❌ Não foi possível criar a pasta.");
            }
        }
    }

    public static void salvarEmArquivo(String caminho, Cliente cliente, String servico) {
        try (FileWriter fw = new FileWriter(caminho, true)) {
            fw.write("Cliente: " + cliente.getNome() + "\n");
            fw.write("Telefone: " + cliente.getTelefone() + "\n");
            fw.write("Serviço: " + servico + "\n");
            fw.write("-----------------------------\n");
        } catch (IOException e) {
            System.out.println("Erro ao salvar agendamento: " + e.getMessage());
        }
    }
}
