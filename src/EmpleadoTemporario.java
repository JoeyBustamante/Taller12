public class EmpleadoTemporario extends Empleado {
    private int mesesContrato;

    public EmpleadoTemporario(String nombre, double salarioBase, int horasTrabajadas, String departamento, int mesesContrato, String genero) {
        super(nombre, salarioBase, horasTrabajadas, 0, departamento, genero);
        this.mesesContrato = mesesContrato;
    }

    @Override
    public double calcularSalario() {
        double salarioTotal = getSalarioBase();
        if (getHorasTrabajadas() > 40) {
            salarioTotal += (getHorasTrabajadas() - 40) * 50;
        }
        salarioTotal += calcularBonoDepartamento();
        return salarioTotal;
    }

    @Override
    public void imprimirDetalles() {
        super.imprimirDetalles();
        System.out.println("Meses de contrato: " + mesesContrato);
    }
}

