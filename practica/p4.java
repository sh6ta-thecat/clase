package practica;

import java.util.Scanner;

public class p4 {
    public static void main(String[] args) {
        Scanner cat = new Scanner(System.in);

        System.out.println("Ingrese primer numero");
        float num1 = cat.nextFloat();
        System.out.println("Ingrese segundo numero");
        float num2 = cat.nextFloat();
        System.out.println("suma: " + (num1+num2));
        System.out.println("resta: " + (num1-num2));
        System.out.println("multiplicacion: " + (num1*num2));
        System.out.println("division: " + (num1/num2));

    }
}
