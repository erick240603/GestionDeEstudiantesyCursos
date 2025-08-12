package mx.edu.itses.electricidad.ybee.gestiondeestudiantesycursos;

public class Estudiante {
    String nombre;
    String matricula;
    double promedio;
    
    public static int contadorEstudiantes = 0;

    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
        contadorEstudiantes++;
    }
}