package practica;
import java.util.Scanner;
public class p1 {
    public static void main(String[] args) {
        Scanner cat = new Scanner(System.in);
        System.out.println("Cual es tu nombre?");
        String nom = cat.nextLine();
        
        System.out.println("Hola "+ nom);
        
    }
}