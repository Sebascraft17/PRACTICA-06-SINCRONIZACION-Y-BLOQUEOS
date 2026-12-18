package vista;

import controlador.HiloDocente;
import modelo.CursoDocente;

public class Main {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        HiloDocente[] docentes = new HiloDocente[5];

        for (int i = 0; i < docentes.length; i++) {
            CursoDocente curso = new CursoDocente("DOCENTE " + (i + 1));
            docentes[i] = new HiloDocente(curso, vista);
            docentes[i].start();
        }

        for (int i = 0; i < docentes.length; i++) {
            try {
                docentes[i].join();
            } catch (InterruptedException e) {
                System.out.println("Error en join: " + e.getMessage());
            }
        }

        vista.mostrarMensajeFinal();
    }
}