/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareapractica;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 *
 * @author PERSONAL
 */
public class TareaPractica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       HashMap<String, Integer> estudiantes = new HashMap<>();

        // Agregar datos
        estudiantes.put("Ana", 9);
        estudiantes.put("Carlos", 8);
        estudiantes.put("Maria", 10);

        // Mostrar información almacenada
        System.out.println("Lista de estudiantes y sus notas:");
        for (Map.Entry<String, Integer> entry : estudiantes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Scanner sc = new Scanner(System.in);

        // Buscar estudiante
        System.out.print("Ingrese el nombre del estudiante que desea buscar: ");
        String buscar = sc.nextLine();

        if (estudiantes.containsKey(buscar)) {
            System.out.println("La nota de " + buscar + " es: " + estudiantes.get(buscar));
        } else {
            System.out.println("Estudiante no encontrado");
        }

        // Eliminar estudiante
        System.out.print("Ingrese el nombre del estudiante que desea eliminar: ");
        String eliminar = sc.nextLine();

        if (estudiantes.containsKey(eliminar)) {
            estudiantes.remove(eliminar);
            System.out.println("Estudiante eliminado");
        } else {
            System.out.println("El estudiante no existe");
        }

        // Mostrar lista final
        System.out.println("Lista actualizada:");
        for (Map.Entry<String, Integer> entry : estudiantes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        sc.close();
    }
}