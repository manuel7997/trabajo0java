import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private ArrayList<Materia> materias; 

    public Estudiante() {
        materias = new ArrayList<>();
    }

    public Estudiante(String nombre, String apellido, int edad, String carrera, double promedio) {
        this();
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setEdad(edad);
        this.setCarrera(carrera);
        this.setPromedio(promedio);
    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    public double calcularPromedio() {
        if (materias.isEmpty()) return 0;

        double suma = 0;
        for (Materia m : materias) {
            suma += m.getCalificacion();
        }
        return suma / materias.size();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            this.nombre = "Desconocido";
        }
    }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) {
        if (apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        } else {
            this.apellido = "Desconocido";
        }
    }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad > 16) {
            this.edad = edad;
        } else {
            this.edad = 17;
        }
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) {
        if (carrera != null && !carrera.trim().isEmpty()) {
            this.carrera = carrera;
        } else {
            this.carrera = "Sin especificar";
        }
    }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            this.promedio = 0;
        }
    }

    public ArrayList<Materia> getMaterias() {
        return materias;
    }
}
