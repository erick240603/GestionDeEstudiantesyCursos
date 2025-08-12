package mx.edu.itses.electricidad.ybee.gestiondeestudiantesycursos;

public class GestorDeEstudiantesyCursos {
   public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Juan Pablo", "YEPI19", 8.9);
        Estudiante estudiante2 = new Estudiante("Benjamin Morales", "BYM212", 8.7);
        Estudiante estudiante3 = new Estudiante("Angel Fernando", "AFLA112", 9.3);

        Curso Poo = new Curso("POO", "ITSES-2025");

        Poo.inscribirEstudiante(estudiante1);
        Poo.inscribirEstudiante(estudiante2);
        Poo.inscribirEstudiante(estudiante3);

        Poo.mostrarPromedio();

        System.out.println("Total de estudiantes registrados: " + Estudiante.contadorEstudiantes);
    }    
}
