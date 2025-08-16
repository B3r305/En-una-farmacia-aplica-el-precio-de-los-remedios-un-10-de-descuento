/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package farmaciaaplicael10.dedescuento;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Farmaciaaplicael10Dedescuento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el costo del medicamento: Q");
        double costo = sc.nextDouble();

        double descuento = costo * 0.10; // 10% de descuento
        double precioFinal = costo - descuento;

        System.out.println("\nDescuento aplicado: Q" + descuento);
        System.out.println("Precio final a pagar: Q" + precioFinal);
    }
    
}
