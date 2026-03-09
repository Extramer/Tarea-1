import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    // Almacenamiento en memoria [cite: 83]
    static ArrayList<Mascota> mascotas = new ArrayList<>();
    static ArrayList<DispositivoLocalizacion> dispositivos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        while (opcion != 6) {
            System.out.println("\n1.Crear Mascota 2.Crear Dispositivo 3.Asociar 4.Añadir Ubicación 5.Ver todo 6.Salir");
            opcion = sc.nextInt(); sc.nextLine(); // Leer opción

            if (opcion == 1) { // [cite: 65, 76]
                System.out.println("ID, Nombre, Tipo, Estado (presiona Enter después de cada uno):");
                mascotas.add(new Mascota(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
                System.out.println("Mascota guardada.");
            } 
            else if (opcion == 2) { // [cite: 67, 77]
                System.out.println("Código y Estado del dispositivo:");
                dispositivos.add(new DispositivoLocalizacion(sc.nextLine(), sc.nextLine()));
                System.out.println("Dispositivo guardado.");
            } 
            else if (opcion == 3) { // [cite: 69, 78]
                System.out.println("Asociando el último dispositivo creado a la última mascota creada...");
                if (!mascotas.isEmpty() && !dispositivos.isEmpty()) {
                    mascotas.get(mascotas.size() - 1).setDispositivo(dispositivos.get(dispositivos.size() - 1));
                    System.out.println("Asociación lista.");
                } else {
                    System.out.println("Faltan mascotas o dispositivos.");
                }
            } 
            else if (opcion == 4) { // [cite: 71, 79]
                System.out.println("ID del registro y Ubicación (ej. Parque):");
                if (!mascotas.isEmpty() && mascotas.get(0).getDispositivo() != null) {
                    mascotas.get(0).getDispositivo().agregarUbicacion(sc.nextLine(), sc.nextLine()); // Usa la sobrecarga
                    System.out.println("Ubicación añadida a la primera mascota.");
                } else {
                    System.out.println("No hay mascotas con dispositivo.");
                }
            } 
            else if (opcion == 5) { // [cite: 73, 79]
                for (Mascota m : mascotas) {
                    System.out.println(m.toString());
                    if (m.getDispositivo() != null) {
                        System.out.println("  " + m.getDispositivo().toString());
                        for (RegistroUbicacion r : m.getDispositivo().getUbicaciones()) {
                            System.out.println("    - " + r.toString());
                        }
                    }
                }
            }
        }
    }
}