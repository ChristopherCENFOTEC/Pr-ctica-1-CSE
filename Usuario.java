import java.util.ArrayList;
import java.util.Scanner;

public class Usuario {
    Scanner scan = new Scanner(System.in);

    private String nombre;
    private int idEmp;
    private String rol;
    private String contrasenia;

        private ArrayList<Usuario> Usuarios = new ArrayList<>();

        public Usuario() {
            Usuarios.add(new Usuario("Romario", 304, "Administrador", "111"));
            Usuarios.add(new Usuario("Christopher", 707, "Usuario", "222"));
        }

    public Usuario(String nombre, int idEmp, String rol, String contrasenia) {
        this.nombre = nombre;
        this.idEmp = idEmp;
        this.rol = rol;
        this.contrasenia = contrasenia;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getIdEmp() {
        return idEmp;
    }

    public String getRol() {
        return rol;
    }
    public String getContrasenia() {
        return contrasenia;
    }
    // Setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIdEmp(int idEmp) {
        this.idEmp = idEmp;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public Usuario login() {
            System.out.println("Ingrese su ID de Empleado por favor: ");
            int id = scan.nextInt();
            System.out.println("Ingrese su contraseña: ");
            String contra = scan.next();

            for (Usuario u : Usuarios) {
                if (u.getIdEmp() == id && u.getContrasenia().equals(contra)) {
                    System.out.println("Inicio de sesión exitoso. Bienvenido " + u.getNombre());
                    return u;
                }
            }
            System.out.println("Acceso denegado. ");
            return null;
        }

}
