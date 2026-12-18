package controlador;

import modelo.CursoDocente;

public class HiloDocente extends Thread {
    private CursoDocente curso;

    public HiloDocente(CursoDocente curso) {
        super(curso.getNombreDocente());
        this.curso = curso;
    }

    @Override
    public void run() {
        double[][] est = curso.getEst();
        double sumaCurso = 0;

        for (int estudiante = 0; estudiante < est.length; estudiante++) {
            double sumPromedio = 0;

            for (int nota = 0; nota < 10; nota++) {
                double n = Math.random() * 10;

                while (n <= 2.0) {
                    n = Math.random() * 10;
                }

                est[estudiante][nota] = n;
                sumPromedio += n;
            }

            double prom = (sumPromedio / 10.0) * 10.0;
            est[estudiante][10] = prom;
            est[estudiante][11] = curso.estado(prom);
            sumaCurso += prom;

            if (est[estudiante][11] == 1) curso.incrementarAprobados();
            else if (est[estudiante][11] == 2) curso.incrementarSuspensos();
            else curso.incrementarReprobados();
        }

        curso.setPromedioTotal(sumaCurso / est.length);

        synchronized (System.out) {
            System.out.println(curso.getNombreDocente() + " - Promedio total: " + curso.getPromedioTotal());
        }
    }

    public CursoDocente getCurso() {
        return curso;
    }
}