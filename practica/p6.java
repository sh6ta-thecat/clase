package practica;

import java.util.*;

public class p6 {
    public static void main(String[] args) {
        Scanner cat = new Scanner(System.in);
        int[] num = new int[5];
        int suma=0;

        for (int i = 0; i < num.length; i++) {
            System.out.println("Ingrese numero " + (i + 1));
            num[i] = cat.nextInt();
            suma +=num[i];
        }
        System.out.println("La media es: "+ suma/num.length);
    }
}
