/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana15;
import java.util.HashSet;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class SEMANA15 {
    public static void main(String[] args) {

        // Crear el conjunto de frutas
        HashSet<String> frutas = new HashSet<>();

        // Agregar frutas
        frutas.add("Manzana");
        frutas.add("Banano");
        frutas.add("Pera");
        frutas.add("Uva");
        frutas.add("Manzana"); // No se repetirá

        // Mostrar frutas guardadas
        System.out.println("Frutas registradas:");
        for (String fruta : frutas) {
            System.out.println("- " + fruta);
        }

        Scanner entrada = new Scanner(System.in);
        // Buscar una fruta
        System.out.print("\nIngrese una fruta para buscar: ");
        String buscar = entrada.nextLine();

        if (frutas.contains(buscar)) {
            System.out.println("La fruta si esta registrada.");
        } else {
            System.out.println("La fruta no esta registrada.");
        }

        // Eliminar una fruta
        System.out.print("\nIngrese una fruta para eliminar: ");
        String eliminar = entrada.nextLine();

        if (frutas.remove(eliminar)) {
            System.out.println("La fruta fue eliminada correctamente.");
        } else {
            System.out.println("No se encontró esa fruta.");
        }

        // Mostrar lista actualizada
        System.out.println("\nLista actualizada de frutas:");
        for (String fruta : frutas) {
            System.out.println("- " + fruta);
        }

        entrada.close();
    }
}

