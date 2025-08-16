package examen;
import java.util.Scanner;
public class Notas {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nota,sp=0,p=0;   
        for(int i=0;i<10;i++){
            System.out.println("Ingrese una nota");
            nota=sc.nextInt();
            if (nota>10){
                System.err.println("La nota ingresada es mayor a la admita");
                break;
            }    
            sp=sp+nota;
        }        
        p=sp/10;
        if(p>7){
            System.out.println("El promedio " + p + " a Promocionado");
        }else if (p>4 && p<7){
            System.out.println("El promedio " + p + " a es Regular");
        }else if (p<4){
            System.out.println("El promedio " + p + " a Reprobado");
        }      
    }  
}
