import java.util.Scanner;

public class RegistroEstudiantes {

    // Guardamos los datos del estudiante aquí
    static String nombreEstudiante = "";
    static double nota1 = 0;
    static double nota2 = 0;
    static double nota3 = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        // El programa se repite hasta que el usuario diga "salir"
        do {
            mostrarMenu(); // mostramos las opciones
            opcion = sc.nextInt(); // leemos la opción del usuario
            sc.nextLine(); // limpiamos el salto de línea

            // Dependiendo de lo que elija, hacemos algo diferente
            switch (opcion) {
                case 1:
                    registrarEstudiante(sc); // registramos estudiante
                    break;
                case 2:
                    mostrarInfoEstudiante(); // mostramos los datos
                    break;
                case 3:
                    double promedio = calcularPromedioEstudiante(); // calculamos promedio
                    if (!nombreEstudiante.equals("")) {
                        System.out.printf("El promedio de %s es: %.2f\n", nombreEstudiante, promedio);
                    }
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente otra vez.");
            }

        } while (opcion != 0); // si elige 0, termina

        sc.close(); // cerramos el scanner
    }

    // Este método solo imprime el menú
    public static void mostrarMenu() {
        System.out.println("""
                *** Sistema de Registro de Estudiantes ***
                1. Registrar datos del estudiante
                2. Mostrar datos del estudiante
                3. Calcular promedio del estudiante
                0. Salir
                Escriba su opción:
                """);
    }

    // Aquí registramos el nombre y las 3 notas del estudiante
    public static void registrarEstudiante(Scanner sc) {
        // Pedimos el nombre, si está vacío volvemos a pedirlo
        do {
            System.out.print("Ingrese el nombre del estudiante: ");
            nombreEstudiante = sc.nextLine();
            if (!validarNombre(nombreEstudiante)) {
                System.out.println("El nombre no puede estar vacío. Intente otra vez.");
            }
        } while (!validarNombre(nombreEstudiante));

        // Pedimos las 3 notas, una por una
        nota1 = pedirNota(sc, "primera");
        nota2 = pedirNota(sc, "segunda");
        nota3 = pedirNota(sc, "tercera");

        System.out.println("¡Estudiante registrado con éxito!");
    }

    // Aquí mostramos los datos guardados
    public static void mostrarInfoEstudiante() {
        if (nombreEstudiante.equals("")) {
            System.out.println("No hay estudiante registrado todavía.");
        } else {
            System.out.println("---- Datos del estudiante ----");
            System.out.println("Nombre: " + nombreEstudiante);
            System.out.println("Nota 1: " + nota1);
            System.out.println("Nota 2: " + nota2);
            System.out.println("Nota 3: " + nota3);
        }
    }

    // Calculamos y devolvemos el promedio de las 3 notas
    public static double calcularPromedioEstudiante() {
        if (nombreEstudiante.equals("")) {
            System.out.println("Primero debe registrar un estudiante.");
            return 0;
        } else {
            return (nota1 + nota2 + nota3) / 3;
        }
    }

    // Verificamos si una nota es válida (debe estar entre 0 y 100)
    public static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 100;
    }

    // Verificamos si el nombre no está vacío
    public static boolean validarNombre(String nombre) {
        return !nombre.isEmpty();
    }

    // Pedimos una nota al usuario y la validamos
    public static double pedirNota(Scanner sc, String orden) {
        double nota = -1;

        while (nota < 0 || nota > 100) {
            System.out.print("Ingrese la " + orden + " nota (entre 0 y 100): ");

            if (sc.hasNextDouble()) {
                nota = sc.nextDouble();
                if (nota < 0 || nota > 100) {
                    System.out.println("La nota debe estar entre 0 y 100.");
                }
            } else {
                System.out.println("Eso no es un número. Intente de nuevo.");
                sc.next(); // limpiar la entrada incorrecta
            }
        }

        sc.nextLine(); // limpiar el salto de línea
        return nota;
    }

}
