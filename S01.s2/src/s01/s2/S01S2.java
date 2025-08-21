package s01.s2;

import java.util.Scanner;

public class S01S2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la frase:");
        String frase = sc.nextLine();
        
        int vocales,mayus,minus;
        
        vocales = Contador.contarVocales(frase);
        mayus = Contador.contarMayus(frase);
        minus = Contador.contarMinus(frase);
        
        System.out.println("La frase ingresada:\nTiene " + vocales + " vocales");
        System.out.println("Tiene " + mayus + " letras mayusculas.");
        System.out.println("Tiene " + minus + " letras minusculas.");
    }
    
}
