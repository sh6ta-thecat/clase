package practica;
import java.util.Scanner;
public class p5 {
    public static void main(String[] args) {
        Scanner cat =  new Scanner(System.in);
        System.out.println("#### Fahrenheit a Celsius ####");
        System.out.println("Ingrese grados Fahrenheit");
        float F = cat.nextFloat();
        float C = (F -32) * 5/9;
        System.out.println("Resultado = " + C);
    }
}
