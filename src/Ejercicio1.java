public class Ejercicio1 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Arianne", "arianne@ejemplo.com");
        Cliente cliente = new Cliente("Ana", "ana@ejemplo.com", 150);
        Administrador admin = new Administrador("Maria", "maria@ejemplo.com", "Gerente General");

        System.out.println("---Usuario---");
        usuario.mostrarPerfil();

        System.out.println("\n---Cliente---");
        cliente.mostrarPerfil();

        System.out.println("\n---Administrador---");
        admin.mostrarPerfil();
    }
}

class Usuario {
    String nombre;
    String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public void mostrarPerfil() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
    }
}

class Cliente extends Usuario {
    int puntos;

    public Cliente(String nombre, String email, int puntos) {
        super(nombre, email);
        this.puntos = puntos;
    }

   @Override
    public void mostrarPerfil() {
        super.mostrarPerfil();
        System.out.println("Puntos: " + puntos);
   }
}

class Administrador extends Usuario {
    String cargo;

    public Administrador(String nombre, String email, String cargo) {
        super(nombre, email);
        this.cargo = cargo;
    }

    @Override
    public void mostrarPerfil() {
        super.mostrarPerfil();
        System.out.println("Cargo: " + cargo);
    }
}
