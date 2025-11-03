import java.util.ArrayList;
import java.util.List;

public class Ejercicio2 {
    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        productos.add(new ProductoFisico("Libro", 19.99, 0.80));
        productos.add(new ProductoDigital("Curso Java", 49.99, 1500));
        productos.add(new ProductoFisico("Camiseta", 15.50, 0.20));
        productos.add(new ProductoDigital("E-book", 9.99, 5));

        System.out.println("---Catalogo---");
        for (Producto p : productos) {
            System.out.println("---------");
            p.mostrarInfo();
        }
    }
}

class Producto {
    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarInfo() {
        System.out.println("Producto: " + nombre);
        System.out.printf("Precio: %.2f%n", precio);
    }
}

class ProductoFisico extends Producto {
    private double pesoKg;

    public ProductoFisico(String nombre, double precio, double pesoKg) {
        super(nombre, precio);
        this.pesoKg = pesoKg;
    }

    public double calcularEnvio() {
        return 5.0 + 1.5 * pesoKg;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("Peso: %.2f%n", pesoKg);
        System.out.printf("Costo de envio: %.2f%n", calcularEnvio());
    }
}

class ProductoDigital extends Producto {
    private int tamanoMB;

    public ProductoDigital(String nombre, double precio, int tamanoMB) {
        super(nombre, precio);
        this.tamanoMB = tamanoMB;
    }

    public String generarLicencia() {
        int sufijo = 1000 + (nombre.length() * 37) % 9000;
        return "LIC-" + nombre.toUpperCase().replace(" ", "") + "-" + sufijo;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tamaño: " + tamanoMB + "MB");
        System.out.println("Liceencia: " + generarLicencia());
    }
}
