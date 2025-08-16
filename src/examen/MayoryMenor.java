package examen;
import java.util.Scanner;
public class MayoryMenor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,pre;
        double des,vf;
        String edad,nom;
        System.out.println("Ingrese un numero");
        n=sc.nextInt();      
        if(n==1){
            System.out.println("El numero ingresado " + n + "es el mayor");
            System.out.println("Ingrese un nombre");
            nom=sc.next();
            System.out.println("Ingrese una edad");
            edad=sc.next();
            System.out.println("El nombre ingresado es" + nom);
            System.out.println("El nombre ingresado es" + edad);
        }else{
            System.out.println("El numero ingresado " + n + " es el mayor");
            System.out.println("Ingrese el valor del producto");
            pre=sc.nextInt();
            des=pre*0.3;
            vf=pre-des;
            System.out.println("El valor original es de Q." + pre);
            System.out.println("El descuento realizado es de Q." + des);
            System.out.println("El valor final del producto Q." + vf);
        }
    } 
}
