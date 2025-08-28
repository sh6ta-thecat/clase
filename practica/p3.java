package practica;

import java.util.Scanner;

public class p3 {
    //
    public static void main(String args[]) {
        Scanner cat = new Scanner(System.in);
        System.out.println("Ingrese el cateto a ");
        int a = cat.nextInt();
        System.out.println("Ingrese el cateto b ");
        int b = cat.nextInt();
        double cateto = Math.sqrt(a * a + b * b);
        System.out.println("El hipotenusa es: " + cateto);
    }
}