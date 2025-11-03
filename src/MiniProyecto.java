import java.util.ArrayList;
import java.util.List;

public class MiniProyecto {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoTiempoCompleto("Arianne", 1200, 200));
        empleados.add(new EmpleadoPorHoras("Ana", 10, 160));
        empleados.add(new EmpleadoTiempoCompleto("Maria", 1500, 300));
        empleados.add(new EmpleadoPorHoras("Juan", 12, 120));

        System.out.println("---Lista de Empleados---");
        for (Empleado e : empleados) {
            System.out.println("-------");
            System.out.println("Empleado: " + e.nombre);
            System.out.printf("Salario calculado: €%.2f%n", e.calcularSalario());
        }
    }
}

class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }
}

class EmpleadoTiempoCompleto extends Empleado {
    private double bono;

    public EmpleadoTiempoCompleto(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}

class EmpleadoPorHoras extends Empleado {
    private double pagoPorHora;
    private int horasTrabajadas;

    public EmpleadoPorHoras(String nombre, double pagoPorHora, int horasTrabajadas) {
        super(nombre, 0);
        this.pagoPorHora = pagoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return pagoPorHora * horasTrabajadas;
    }
}


