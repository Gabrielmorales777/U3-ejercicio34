
public class AyudanteCatedra extends PersonalUniversitario {

    private int practicasAsignadas;

    public AyudanteCatedra(String nombre, String legajo,
                           int antiguedadAnios,
                           int practicasAsignadas) {

        super(nombre, legajo, antiguedadAnios);
        this.practicasAsignadas = practicasAsignadas;
    }

    @Override
    public double calcularSalario() {
        double sueldoBase = 500000;
        double adicionalPracticas = practicasAsignadas * 20000;
        double bonoAntiguedad = sueldoBase * 0.02 * antiguedadAnios;

        return sueldoBase + adicionalPracticas + bonoAntiguedad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== AYUDANTE DE CÁTEDRA ===");
        super.mostrarInformacion();
        System.out.println("Prácticas asignadas: " + practicasAsignadas);
        System.out.println("Salario bruto: $" + calcularSalario());
    }
}
