package s01.s2;

public class Contador {
    
    public static int contarVocales(String frase) {
        int contador =0;
        
        for (int i=0;i<frase.length();i++) {
            char c= Character.toLowerCase(frase.charAt(i));
            
            if (c=='a' ||c=='e' ||c=='i' ||c=='o' ||c=='u'){
                contador++;
            }
        }
        return contador;
    }
    
    public static int contarMayus(String frase) {
        int contador =0;
        
        for (int i=0;i<frase.length();i++){
            char c=frase.charAt(i);
            
            if (Character.isUpperCase(c)){
                contador++;
            }
        }
        return contador;
    }
    
    public static int contarMinus(String frase) {
        int contador=0;
        
        for (int i=0;i<frase.length();i++){
            char c=frase.charAt(i);
            
            if (Character.isLowerCase(c)){
                contador++;
            }
        }
        return contador;
    }
}

