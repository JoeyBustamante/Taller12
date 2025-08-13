import java.util.List;

public class BuscadorEmpleado {
    private BuscadorEmpleado() {} // Evita instanciación

    public static Empleado buscarEmpleadoPorNombre(String nombre, List<Empleado> empleados) {
        for (Empleado empleado : empleados) {
            if (empleado.getNombre().equalsIgnoreCase(nombre)) {
                return empleado;
            }
        }
        return null;
    }

    // Más metodos
}
