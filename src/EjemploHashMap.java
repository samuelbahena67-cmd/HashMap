import java.util.HashMap;
import java.util.Scanner;

public class EjemploHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Perro> mapaPerros = new HashMap<>();

        mapaPerros.put(1, new Perro("Firulais", 3));
        mapaPerros.put(2, new Perro("Rex", 5));
        mapaPerros.put(3, new Perro("Luna", 2));
        mapaPerros.put(4, new Perro("Thor", 4));
        mapaPerros.put(5, new Perro("Toby", 6));
        mapaPerros.put(6, new Perro("Poseidon", 1));
        mapaPerros.put(7, new Perro("Rocky", 3));
        mapaPerros.put(8, new Perro("Manchas", 7));
        mapaPerros.put(9, new Perro("Simba", 2));
        mapaPerros.put(10, new Perro("Zeus", 5));

        int opcion;
        do {
            System.out.println("\n===== Menú HashMap de perros =====");
            System.out.println("1. Mostrar contenido del HashMap");
            System.out.println("2. Obtener valor de dos objetos");
            System.out.println("3. Eliminar dos objetos");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Contenido del HashMap ---");
                    for (Integer clave : mapaPerros.keySet()) {
                        System.out.println(clave + "." + mapaPerros.get(clave));
                    }
                    break;

                case 2:
                    System.out.print("\nIngresa la clave del primer perro a obtener: ");
                    int clave1 = sc.nextInt();
                    System.out.print("Ingresa la clave del segundo perro a obtener: ");
                    int clave2 = sc.nextInt();

                    System.out.println("\nPerro con clave " + clave1 + ": " + mapaPerros.get(clave1));
                    System.out.println("Perro con clave " + clave2 + ": " + mapaPerros.get(clave2));
                    break;

                case 3:
                    System.out.print("\nIngresa la clave del primer perro a eliminar: ");
                    int eliminar1 = sc.nextInt();
                    System.out.print("Ingresa la clave del segundo perro a eliminar: ");
                    int eliminar2 = sc.nextInt();

                    mapaPerros.remove(eliminar1);
                    mapaPerros.remove(eliminar2);

                    System.out.println("\nPerros eliminados. Contenido actual del HashMap:");
                    for (Integer clave : mapaPerros.keySet()) {
                        System.out.println(clave + "." + mapaPerros.get(clave));
                    }
                    break;

                case 4:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpción no válida, intenta de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }
}