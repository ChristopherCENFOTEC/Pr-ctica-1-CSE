import java.time.LocalDate;

public class ticket {
        //Atributos
        private String nombre;
        private static int sumaId = 0;
        private int id;
        private String descripcion;
        private LocalDate fechaCrea;
        private int cantidad;
        private LocalDate fechaResol;
        private byte prioridad;

        //Métodos
        //Constructor
        public ticket(String nombre, int id, String descripcion, LocalDate fechaCrea, int cantidad, LocalDate fechaResol, byte prioridad){
            this.nombre = nombre;
            this.id = ++sumaId;
            this.descripcion = descripcion;
            this.fechaCrea = fechaCrea;
            this.cantidad = cantidad;
            this.fechaResol = null;
            this.prioridad = prioridad;

        }
        // Getters
        public String getNombre() {
            return nombre;
        }

        public int getId() {
            return id;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public LocalDate getFechaCrea() {
            return fechaCrea;
        }

        public byte getPrioridad() {
            return prioridad;
        }

        public int getCantidad() {
            return cantidad;
        }

        public LocalDate getFechaResol() {
            return fechaResol;
        }

    // Setters
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }

        public void setFechaCrea(LocalDate fechaCrea) {
            this.fechaCrea = fechaCrea;
        }

        public void setPrioridad(byte prioridad) {
            this.prioridad = prioridad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public void setFechaResol(LocalDate fechaResol) {
            this.fechaResol = fechaResol;
        }

    public String toString(){
            return " Nombre: " + nombre +
                    "\n ID único: " + id +
                    "\n Descripción: " + descripcion +
                    "\n Fecha de Creación: " + fechaCrea +
                    "\n Cantidad: " + cantidad +
                    "\n Fecha de Resolución: " + fechaResol +
                    "\n Prioridad: " + prioridad + "\n";
        }
}