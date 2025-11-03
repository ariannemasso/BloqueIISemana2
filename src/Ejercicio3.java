import java.util.ArrayList;
import java.util.List;

public class Ejercicio3 {
    public static void main(String[] args) {
        List<OperacionBancaria> operaciones = new ArrayList<>();

        operaciones.add(new Deposito("Arianne", 500));
        operaciones.add(new Retiro("Ana", 200));
        operaciones.add(new Transferencia("Maria", "Juan", 150));

        System.out.println("---Registro de Operaciones---");
        for (OperacionBancaria op : operaciones) {
            System.out.println("----------");
            op.ejecutar();
        }
    }
}

class OperacionBancaria {
    public void ejecutar() {
        System.out.println("Ejecutando operacion bancaria...");
    }
}

class Deposito extends OperacionBancaria {
    private String cliente;
    private double monto;

    public Deposito(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
    }
    @Override
    public void ejecutar() {
        System.out.println("Deposito realizado por: " + cliente);
        System.out.printf("Monto depositado: %.2f%n", monto);
    }
}

class Retiro extends OperacionBancaria {
    private String cliente;
    private double monto;

    public Retiro(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
    }
    @Override
    public void ejecutar() {
        System.out.println("Retiro realizado por: " + cliente);
        System.out.printf("Monto retiro: %.2f%n", monto);
    }
}

class Transferencia extends OperacionBancaria {
    private String remitente;
    private String destinario;
    private double monto;

    public Transferencia(String remitente, String destinario, double monto) {
        this.remitente = remitente;
        this.destinario = destinario;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        System.out.println("Transferencia realizado por: " + remitente + " a " + destinario);
        System.out.printf("Monto transferencia: %.2f%n", monto);
    }
}