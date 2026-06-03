import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Classe principal do Servidor RMI.
 * Responsável por:
 *  1. Criar a instância do objeto remoto (CalculadoraImpl)
 *  2. Criar ou localizar o RMI Registry na porta configurada
 *  3. Registrar o objeto remoto com um nome de serviço
 */
public class Servidor {

    private static final int PORTA = Integer.parseInt(
        System.getenv().getOrDefault("RMI_PORT", "1099")
    );
    private static final String NOME_SERVICO = "CalculadoraRemota";

    public static void main(String[] args) {
        try {
            System.out.println("===========================================");
            System.out.println("  Calculadora Distribuída RMI - Servidor  ");
            System.out.println("===========================================");

            // Cria a implementação do objeto remoto
            CalculadoraImpl calculadora = new CalculadoraImpl();
            System.out.println("[INFO] Objeto remoto criado com sucesso.");

            // Cria o RMI Registry localmente na porta definida
            Registry registry = LocateRegistry.createRegistry(PORTA);
            System.out.println("[INFO] RMI Registry iniciado na porta " + PORTA);

            // Registra o objeto remoto no Registry com o nome do serviço
            registry.rebind(NOME_SERVICO, calculadora);
            System.out.println("[INFO] Serviço '" + NOME_SERVICO + "' registrado com sucesso.");
            System.out.println("[INFO] Servidor aguardando conexões...");
            System.out.println("===========================================");

            // Mantém o servidor rodando indefinidamente
            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("[ERRO FATAL] Falha ao iniciar servidor: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
