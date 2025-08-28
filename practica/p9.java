package practica;

import java.util.Scanner;

public class p9 {
    public static void main(String[] args) {
        Scanner cat =  new Scanner(System.in);
        System.out.println("Ingrese punto A");
        int num1 = cat.nextInt();
        System.out.println("Ingrese punto B");
        int num2 = cat.nextInt();
        int dist = Math.abs(num1-num2);
        System.out.println("Distancia: "+dist);

    }
}
