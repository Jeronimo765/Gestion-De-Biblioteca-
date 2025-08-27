public class Usuario {
    String nombre;
    Integer idUsuario;
    Libro[] librosPrestados;

    public Usuario(String nombre, int idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.librosPrestados = new Libro[3];
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("IdUsuario: " + idUsuario);
        System.out.println("Libros prestados:");
        for (int i = 0; i < librosPrestados.length; i++) {
            if (librosPrestados[i] != null) {
                System.out.println("- " + librosPrestados[i].titulo);
            }
        }
    }

    public void agregarPrestamo(Libro libro) {
        for (int i = 0; i < librosPrestados.length; i++) {
            if (librosPrestados[i] == null) {
                librosPrestados[i] = libro;
                System.out.println("Prestado: " + libro.titulo);
                return;
            }
        }
        System.out.println(" ya tiene 3 libros prestados.");
    }

    public void devolverLibro(Libro libro) {
        for (int i = 0; i < librosPrestados.length; i++) {
            if (librosPrestados[i] == libro) {
                librosPrestados[i] = null;
                System.out.println("Libro devuelto: " + libro.titulo);
                return;
            }
        }
        System.out.println("Este libro no estaba prestado");
    }
}
