
public class ProfesorTitular extends PersonalUniversitario {

    private int horasFrenteAlumnos;
    private String categoriaDocencia;

    public ProfesorTitular(String nombre, String legajo,
                           int antiguedadAnios,
                           int horasFrenteAlumnos,
                           String categoriaDocencia) {

        super(nombre, legajo, antiguedadAnios);
        this.horasFrenteAlumnos = horasFrenteAlumnos;
        this.categoriaDocencia = categoriaDocencia;
    }

    @Override
    public double calcularSalario() {
        double sueldoBase = 800000;
        double adicionalHoras = horasFrenteAlumnos * 15000;
        double bonoAntiguedad = sueldoBase * 0.02 * antiguedadAnios;

        return sueldoBase + adicionalHoras + bonoAntiguedad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== PROFESOR TITULAR ===");
        super.mostrarInformacion();
        System.out.println("Horas frente a alumnos: " + horasFrenteAlumnos);
        System.out.println("Categoría docente: " + categoriaDocencia);
        System.out.println("Salario bruto: $" + calcularSalario());
    }
}
