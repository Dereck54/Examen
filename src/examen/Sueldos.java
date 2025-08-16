package examen;
import java.util.Scanner;
public class Sueldos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int emp,suel,cont1=0,cont2=0,cont3=0,tot=0; 
        System.out.println("Ingrese una cantidad de empleados");
        emp=sc.nextInt();
        for(int i=0;i<emp;i++){
            System.out.println("Ingrese un sueldo");
            suel=sc.nextInt();
            if(suel>=100 && suel<=500){
            tot=tot+suel;
            if(suel==100){
                cont1++;
            }else if(suel==300){
                cont2++;
            }else if(suel>300){
                cont3++;
            }
            }else{
                System.err.println("El sueldo Ingresado es mayor al permitido");
                break;
            }
        }
        System.out.println("Hay un total de " + cont1 + " que cobran Q.100");
        System.out.println("Hay un total de " + cont2 + " que cobran Q.300");
        System.out.println("Hay un total de " + cont3 + " que cobran mas de Q.300");
        System.out.println("Los gastos de la empresa son de Q."+tot);
    }
}
