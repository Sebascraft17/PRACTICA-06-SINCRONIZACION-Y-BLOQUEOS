package modelo;

public class CursoDocente {
    private String nombreDocente;
    private double[][] est = new double[30][12];
    private double promedioTotal;
    private int aprobados = 0;
    private int suspensos = 0;
    private int reprobados = 0;

    public CursoDocente(String nombreDocente) {
        this.nombreDocente = nombreDocente;
    }

    public int estado(double promedio) {
        if (promedio >= 70) {
            return 1;
        } else if (promedio >= 65 && promedio < 70) {
            return 2;
        } else {
            return 3;
        }
    }

    public String textoEstado(double codigo) {
        if (codigo == 1) return "APROBADO";
        if (codigo == 2) return "SUSPENSO";
        return "REPROBADO";
    }

    public String getNombreDocente() {
        return nombreDocente;
    }

    public double[][] getEst() {
        return est;
    }

    public double getPromedioTotal() {
        return promedioTotal;
    }

    public void setPromedioTotal(double promedioTotal) {
        this.promedioTotal = promedioTotal;
    }

    public void incrementarAprobados() {
        this.aprobados++;
    }

    public void incrementarSuspensos() {
        this.suspensos++;
    }

    public void incrementarReprobados() {
        this.reprobados++;
    }

    public double getPorcentajeAprobados() {
        return (aprobados * 100.0) / est.length;
    }

    public double getPorcentajeSuspensos() {
        return (suspensos * 100.0) / est.length;
    }

    public double getPorcentajeReprobados() {
        return (reprobados * 100.0) / est.length;
    }
}