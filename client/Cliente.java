import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class Cliente {

    private static final String HOST = System.getenv().getOrDefault("RMI_HOST", "localhost");
    private static final int PORTA = Integer.parseInt(
        System.getenv().getOrDefault("RMI_PORT", "1099")
    );
    private static final String NOME_SERVICO = "CalculadoraRemota";

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Calculadora Distribuída RMI - Cliente   ");
        System.out.println("===========================================");
        System.out.printf("[INFO] Conectando em %s:%d ...%n", HOST, PORTA);

        try {
            Registry registry = LocateRegistry.getRegistry(HOST, PORTA);

            CalculadoraRemota calc = (CalculadoraRemota) registry.lookup(NOME_SERVICO);
            System.out.println("[INFO] Conexão estabelecida. Executando operações...");
            System.out.println("-------------------------------------------");

            executarOperacoes(calc);

            testarErros(calc);

        } catch (Exception e) {
            System.err.println("[ERRO] Falha na comunicação com o servidor: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    private static void executarOperacoes(CalculadoraRemota calc) throws Exception {
        double a = 15.0;
        double b = 4.0;

        System.out.printf("Operandos: a = %.1f  |  b = %.1f%n%n", a, b);

        System.out.printf("  Soma:           %.1f + %.1f = %.4f%n",    a, b, calc.somar(a, b));
        System.out.printf("  Subtração:      %.1f - %.1f = %.4f%n",    a, b, calc.subtrair(a, b));
        System.out.printf("  Multiplicação:  %.1f * %.1f = %.4f%n",    a, b, calc.multiplicar(a, b));
        System.out.printf("  Divisão:        %.1f / %.1f = %.4f%n",    a, b, calc.dividir(a, b));
        System.out.printf("  Potência:       %.1f ^ %.1f = %.4f%n",    a, b, calc.potencia(a, b));
        System.out.printf("  Raiz Quadrada:  √%.1f       = %.4f%n",    a,    calc.raizQuadrada(a));
        System.out.printf("  Módulo:         %.1f %% %.1f  = %.4f%n",  a, b, calc.modulo(a, b));

        System.out.println("-------------------------------------------");
        System.out.println("[OK] Todas as operações executadas com sucesso.");
    }

    private static void testarErros(CalculadoraRemota calc) {
        System.out.println("\n--- Teste de Tratamento de Erros ---");

        try {
            calc.dividir(10, 0);
        } catch (Exception e) {
            System.out.println("[Capturado] Divisão por zero: " + e.getMessage());
        }

        try {
            calc.raizQuadrada(-9);
        } catch (Exception e) {
            System.out.println("[Capturado] Raiz de negativo: " + e.getMessage());
        }

        System.out.println("===========================================");
        System.out.println("[FIM] Cliente encerrado.");
    }
}
