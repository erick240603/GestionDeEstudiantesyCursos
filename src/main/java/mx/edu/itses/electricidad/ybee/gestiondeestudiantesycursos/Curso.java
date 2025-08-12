package mx.edu.itses.electricidad.ybee.gestiondeestudiantesycursos;

public class Curso {
    String nombre;
    String codigo;
    Estudiante estudianteInscrito; 
    
    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estudianteInscrito = null; 
    }

    public void inscribirEstudiante(Estudiante estudiante) {
        this.estudianteInscrito = estudiante;
        System.out.println("Estudiante " + estudiante.nombre + " inscrito en el curso de " + this.nombre);
    }
    
    public void mostrarPromedio() {
        if (this.estudianteInscrito != null) {
            System.out.println("El promedio del estudiante inscrito en " + this.nombre + " es: " + estudianteInscrito.promedio);
        } else {
            System.out.println("No hay estudiantes inscritos en este curso.");
        }
    }
}