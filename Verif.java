
package javaapplication79;

import java.util.Scanner;
public class JavaApplication79 {
    public static String verif(double x){
        if (x == 0) {
           return ("NEUTRO");
        } else if (x < 0) {
            return ("NEGATIVO");
        } else {
            return ("POSITIVO");
        }
        
    }
    
    public static void main(String[] args) {
        Scanner doido = new Scanner(System.in);
        System.out.println("Esse sistema retorna se seu valor é Positivo, Negativo ou Neutro");
        System.out.print("Seu valor:   ");
        double valor = doido.nextDouble();
        System.out.println("O valor " + valor + " é " + verif(valor));
    }
    
}
