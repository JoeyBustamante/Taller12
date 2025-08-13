public class EmpleadoPorHoras extends Empleado {

    public EmpleadoPorHoras(String nombre, int horasTrabajadas, double tarifaHora, String departamento, String genero) {
        super(nombre, 0, horasTrabajadas, tarifaHora, departamento, genero);
    }

    @Override
    public double calcularSalario() {
        double salario = getHorasTrabajadas() * getTarifaHora();
        salario += calcularBonoDepartamento();
        return salario;
    }
}
