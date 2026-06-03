import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementação concreta da Calculadora Remota.
 * Estende UnicastRemoteObject para ser exportada como objeto remoto RMI.
 * Aplica OO: encapsulamento da lógica de negócio, herança de UnicastRemoteObject.
 */
public class CalculadoraImpl extends UnicastRemoteObject implements CalculadoraRemota {

    private static final long serialVersionUID = 1L;

    public CalculadoraImpl() throws RemoteException {
        super();
    }

    @Override
    public double somar(double a, double b) throws RemoteException {
        double resultado = a + b;
        log("somar", a, b, resultado);
        return resultado;
    }

    @Override
    public double subtrair(double a, double b) throws RemoteException {
        double resultado = a - b;
        log("subtrair", a, b, resultado);
        return resultado;
    }

    @Override
    public double multiplicar(double a, double b) throws RemoteException {
        double resultado = a * b;
        log("multiplicar", a, b, resultado);
        return resultado;
    }

    @Override
    public double dividir(double a, double b) throws RemoteException, ArithmeticException {
        if (b == 0) {
            System.out.println("[ERRO] Tentativa de divisão por zero.");
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }
        double resultado = a / b;
        log("dividir", a, b, resultado);
        return resultado;
    }

    @Override
    public double potencia(double base, double expoente) throws RemoteException {
        double resultado = Math.pow(base, expoente);
        System.out.printf("[Servidor] potencia(%.2f, %.2f) = %.4f%n", base, expoente, resultado);
        return resultado;
    }

    @Override
    public double raizQuadrada(double numero) throws RemoteException, ArithmeticException {
        if (numero < 0) {
            System.out.println("[ERRO] Raiz quadrada de número negativo.");
            throw new ArithmeticException("Não é possível calcular raiz quadrada de número negativo.");
        }
        double resultado = Math.sqrt(numero);
        System.out.printf("[Servidor] raizQuadrada(%.2f) = %.4f%n", numero, resultado);
        return resultado;
    }

    @Override
    public double modulo(double a, double b) throws RemoteException, ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Módulo por zero não é permitido.");
        }
        double resultado = a % b;
        log("modulo", a, b, resultado);
        return resultado;
    }

    private void log(String operacao, double a, double b, double resultado) {
        System.out.printf("[Servidor] %s(%.2f, %.2f) = %.4f%n", operacao, a, b, resultado);
    }
}
