package examen;
import java.util.Scanner;
public class Farmacia {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int pre;
        double des,pref;
        System.out.println("Ingrese el costo de un medicamento");
        pre=sc.nextInt();
        des=pre*0.1;
        pref=pre-des;
        System.out.println("El valor original es de Q." + pre);
        System.out.println("El descuento realizado es de Q." + des);
        System.out.println("El precio final del producto Q." + pref);
    }
}
