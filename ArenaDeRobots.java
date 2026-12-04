import java.util.ArrayList;
import java.util.Scanner;

public class ArenaDeRobots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();

        System.out.print("¿Cuántos robots van a participar? ");
        int cantidad = sc.nextInt();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Robot " + i);
            sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Energía: ");
            int energia = sc.nextInt();
            System.out.print("Ataque: ");
            int ataque = sc.nextInt();

            Robot robot = new Robot(nombre, energia, ataque);
            arena.add(robot);
        }

        int turno = 1;
        while (arena.size() > 1) {
            System.out.println("===== Turno " + turno + " =====");

            for (int i = 0; i < arena.size(); i++) {
                System.out.print(i + ". ");
                arena.get(i).mostrarEstado();
            }

            System.out.print("Número del robot que juega: ");
            int posicion = sc.nextInt();
            Robot actual = arena.get(posicion);

            System.out.println("1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Número del robot a atacar: ");
                int posObjetivo = sc.nextInt();
                Robot objetivo = arena.get(posObjetivo);

                actual.atacar(objetivo);

                if (objetivo.energia <= 0) {
                    System.out.println(objetivo.nombre + " quedó fuera de combate");
                    arena.remove(objetivo);
                }
            } else if (opcion == 2) {
                actual.reparar();
            }

            turno++;
        }

        System.out.println("Ganador: " + arena.get(0).nombre);
        sc.close();
    }
}