import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Persona[] personas = capturarPersonas(scanner);

        System.out.println("\n=== Personas capturadas ===");
        mostrarNombreYGenero(personas);

        System.out.println("\n=== Resultados ===");
        System.out.println("Promedio de edades: " + calcularPromedioEdades(personas));
        System.out.println("Cantidad de personas de género Masculino: " + contarGeneroMasculino(personas));
        System.out.println("Cantidad de personas de género Femenino: " + contarGeneroFemenino(personas));

        scanner.close();
    }

    public static Persona[] capturarPersonas(Scanner scanner) {
        Persona[] personas = new Persona[5];

        for (int i = 0; i < personas.length; i++) {
            System.out.println("\nIngrese los datos de la persona #" + (i + 1));

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Apellido: ");
            String apellido = scanner.nextLine();

            System.out.print("Género Masculino/Femenino: ");
            String genero = scanner.nextLine();

            System.out.print("Edad: ");
            int edad = scanner.nextInt();
            scanner.nextLine();

            personas[i] = new Persona(nombre, apellido, genero, edad);
        }

        return personas;
    }

    public static void mostrarNombreYGenero(Persona[] personas) {
        for (Persona persona : personas) {
            System.out.println(persona.obtenerNombreYGenero());
        }
    }

    public static double calcularPromedioEdades(Persona[] personas) {
        int sumaEdades = 0;

        for (Persona persona : personas) {
            sumaEdades += persona.getEdad();
        }

        return (double) sumaEdades / personas.length;
    }

    public static int contarGeneroMasculino(Persona[] personas) {
        int contador = 0;

        for (Persona persona : personas) {
            if (persona.getGenero().equalsIgnoreCase("Masculino")) {
                contador++;
            }
        }

        return contador;
    }

    public static int contarGeneroFemenino(Persona[] personas) {
        int contador = 0;

        for (Persona persona : personas) {
            if (persona.getGenero().equalsIgnoreCase("Femenino")) {
                contador++;
            }
        }

        return contador;
    }
}