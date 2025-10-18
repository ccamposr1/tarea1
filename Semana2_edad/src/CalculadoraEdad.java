import java.util.Scanner;

public class CalculadoraEdad {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer entradas desde la consola
        Scanner scanner = new Scanner(System.in);

        // Solicitar el nombre del usuario
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        // Solicitar el año de nacimiento
        System.out.print("Ingresa tu año de nacimiento: ");
        int anioNacimiento = scanner.nextInt();

        // Calcular la edad aproximada
        int anioActual = 2025;
        int edad = anioActual - anioNacimiento;

        // Mostrar el resultado
        System.out.println("Hola " + nombre + ", tu edad aproximada es: " + edad + " años.");

        // Cerrar el scanner
        scanner.close();
    }
}
