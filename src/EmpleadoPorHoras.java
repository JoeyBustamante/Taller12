public class EmpleadoPorHoras extends Empleado {
    private double tarifaHora;

    public EmpleadoPorHoras(String nombre, int horasTrabajadas, double tarifaHora, String departamento, String genero) {
        super(nombre, 0, horasTrabajadas, departamento, genero);
    }

    @Override
    public double calcularSalario() {
        double salario = getHorasTrabajadas() * getTarifaHora();
        salario += calcularBonoDepartamento();
        return salario;
    }


    public double getTarifaHora() {
        return tarifaHora;
    }
    
}
