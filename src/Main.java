// Clase Main
public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("David", 1200);
        Programador programador = new Programador("Rober", 1500, "Java");
        Gerente gerente = new Gerente("Teresa", 2000, "IT");

        // Mostrar datos
        System.out.println(empleado);
        System.out.println("Salario final: " + empleado.calcularSalario());

        System.out.println(programador);
        System.out.println("Salario final: " + programador.calcularSalario());

        System.out.println(gerente);
        System.out.println("Salario final: " + gerente.calcularSalario());
    }
}
