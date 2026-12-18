package vista;

import modelo.CursoDocente;

public class VistaConsola {

    public synchronized void imprimirTabla(CursoDocente curso) {
        double[][] est = curso.getEst();

        System.out.println("\n*****************************************************************************************");
        System.out.println(curso.getNombreDocente());
        System.out.println("*****************************************************************************************");
        System.out.printf("%-14s", "ESTUDIANTE");
        for (int n = 1; n <= 10; n++) {
            System.out.printf("%-7s", "N" + n);
        }
        System.out.printf("%-10s %-10s%n", "PROMEDIO", "ESTADO");

        for (int i = 0; i < est.length; i++) {
            System.out.printf("%-14s", "estudiante" + (i + 1));
            for (int j = 0; j < 10; j++) {
                System.out.printf("%-7.1f", est[i][j]);
            }
            System.out.printf("%-10.1f %-10s%n", est[i][10], curso.textoEstado(est[i][11]));
        }

        System.out.printf("%nPromedio total: %.1f/100%n", curso.getPromedioTotal());
        System.out.printf("%% de Aprobados:  %.1f%%%n", curso.getPorcentajeAprobados());
        System.out.printf("%% de Suspensos:  %.1f%%%n", curso.getPorcentajeSuspensos());
        System.out.printf("%% de Reprobados: %.1f%%%n", curso.getPorcentajeReprobados());
    }

    public void mostrarMensajeFinal() {
        System.out.println("\n=== TODOS LOS DOCENTES HAN FINALIZADO EL REGISTRO ===");
    }
}