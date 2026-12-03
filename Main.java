
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<PersonalUniversitario> personal = new ArrayList<>();

        personal.add(new ProfesorTitular(
                "Gabriel Morales", "P001",
                10, 20, "Titular"
        ));

        personal.add(new Investigador(
                "Martina López", "I002",
                5, 8, 150000
        ));

        personal.add(new AyudanteCatedra(
                "Lucas Fernández", "A003",
                3, 6
        ));

        System.out.println("==================================");
        System.out.println(" REPORTE DE PERSONAL UNIVERSITARIO");
        System.out.println("==================================\n");

        double totalSalarios = 0;

        for (PersonalUniversitario empleado : personal) {

            empleado.mostrarInformacion();

            double salario = empleado.calcularSalario();
            totalSalarios += salario;

            System.out.println();
        }

        System.out.println("----------------------------------");
        System.out.println("Total de salarios brutos: $"
                + totalSalarios);
    }
}
