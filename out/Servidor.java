import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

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

            CalculadoraImpl calculadora = new CalculadoraImpl();
            System.out.println("[INFO] Objeto remoto criado com sucesso.");

            Registry registry = LocateRegistry.createRegistry(PORTA);
            System.out.println("[INFO] RMI Registry iniciado na porta " + PORTA);

            registry.rebind(NOME_SERVICO, calculadora);
            System.out.println("[INFO] Serviço '" + NOME_SERVICO + "' registrado com sucesso.");
            System.out.println("[INFO] Servidor aguardando conexões...");
            System.out.println("===========================================");

            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("[ERRO FATAL] Falha ao iniciar servidor: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
