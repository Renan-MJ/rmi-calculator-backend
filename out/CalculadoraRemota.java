import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculadoraRemota extends Remote {

    double somar(double a, double b) throws RemoteException;

    double subtrair(double a, double b) throws RemoteException;

    double multiplicar(double a, double b) throws RemoteException;

    double dividir(double a, double b) throws RemoteException, ArithmeticException;

    double potencia(double base, double expoente) throws RemoteException;

    double raizQuadrada(double numero) throws RemoteException, ArithmeticException;

    double modulo(double a, double b) throws RemoteException, ArithmeticException;
}
