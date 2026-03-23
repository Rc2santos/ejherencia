// Superclase
class Empleado {
    protected String nombre;
    protected double salarioBase;

    // Constructor
    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método calcular salario
    public double calcularSalario() {
        return salarioBase;
    }

    // toString
    @Override
    public String toString() {
        return "Empleado: " + nombre + ", Salario Base: " + salarioBase;
    }
}
