public abstract class Empleado {
    private String nombre;
    private double salarioBase;
    private int horasTrabajadas;
    private String departamento;
    private double tarifaHora;
    private String genero;

    public Empleado(String nombre, double salarioBase, int horasTrabajadas, double tarifaHora, String departamento, String genero) {
        validarHoras(horasTrabajadas);
        validarSalario(salarioBase);
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
        this.departamento = departamento;
        this.genero = genero;
    }

    public abstract double calcularSalario();

    protected void validarHoras(int horas) {
        if (horas < 0) {
            throw new IllegalArgumentException("Las horas trabajadas deben ser >= 0");
        }
    }

    protected void validarSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("El salario debe ser >= 0");
        }
    }

    protected double calcularBonoDepartamento() {
        return switch (departamento) {
            case "Sistemas" -> 20;
            case "Contabilidad" -> 10;
            default -> 0;
        };
    }

    public void imprimirDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Género: " + genero);
        System.out.println("Salario: " + calcularSalario());
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Departamento: " + departamento);
    }

    public String getNombre() { return nombre; }
    public double getSalarioBase() { return salarioBase; }
    public int getHorasTrabajadas() { return horasTrabajadas; }
    public double getTarifaHora() { return tarifaHora; }
    public String getDepartamento() { return departamento; }
    public String getGenero() { return genero; }
}
