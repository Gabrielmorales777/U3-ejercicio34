
public class Investigador extends PersonalUniversitario {

    private int cantidadPapers;
    private double subsidioAsignado;

    public Investigador(String nombre, String legajo,
                        int antiguedadAnios,
                        int cantidadPapers,
                        double subsidioAsignado) {

        super(nombre, legajo, antiguedadAnios);
        this.cantidadPapers = cantidadPapers;
        this.subsidioAsignado = subsidioAsignado;
    }

    @Override
    public double calcularSalario() {
        double sueldoBase = 900000;
        double bonoInvestigacion = cantidadPapers * 25000;
        double bonoAntiguedad = sueldoBase * 0.02 * antiguedadAnios;

        return sueldoBase + bonoInvestigacion
                + subsidioAsignado + bonoAntiguedad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== INVESTIGADOR ===");
        super.mostrarInformacion();
        System.out.println("Papers publicados: " + cantidadPapers);
        System.out.println("Subsidio asignado: $" + subsidioAsignado);
        System.out.println("Salario bruto: $" + calcularSalario());
    }
}
