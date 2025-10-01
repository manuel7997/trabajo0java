public class App {
    public static void main(String[] args) {
        Carrera carrera = new Carrera("Ingeniería en Sistemas");

        Estudiante e1 = new Estudiante("Juan", "Pérez", 18, "Ingeniería en Sistemas", 0);
        Estudiante e2 = new Estudiante("María", "López", 20, "Ingeniería en Sistemas", 0);
        Materia m1 = new Materia("Programación", "PRG101", 6, 9);
        Materia m2 = new Materia("Matemática", "MAT101", 5, 8);
        Materia m3 = new Materia("Base de Datos", "BD101", 4, 7);

        e1.agregarMateria(m1);
        e1.agregarMateria(m2);

        e2.agregarMateria(m2);
        e2.agregarMateria(m3);

        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);

        System.out.println(e1.getNombre() + " promedio: " + e1.calcularPromedio());
        System.out.println(e2.getNombre() + " promedio: " + e2.calcularPromedio());

        carrera.listarEstudiantes();

        Estudiante buscado = carrera.buscarEstudiante("María");
        if (buscado != null) {
            System.out.println("Estudiante encontrado: " + buscado.getNombre() + " " + buscado.getApellido());
        } else {
            System.out.println("Estudiante no encontrado");
        }
    }
}

