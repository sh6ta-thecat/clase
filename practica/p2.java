package practica;
import java.util.Scanner;
class p2 {
    public static void main(String[] args) {
        Scanner cat = new Scanner(System.in);
        
        System.out.println("ingrese largo");
        int l = cat.nextInt();
        System.out.println("ingrese ancho");
        int a = cat.nextInt();
        int p = 2*(l+a);
        int area = l*a;
        
        System.out.println("El perimetro es: " + p);
        System.out.println("El area es: " + area);
    }
}