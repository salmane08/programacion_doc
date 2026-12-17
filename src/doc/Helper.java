package doc;

import java.util.ArrayList;
import java.util.List;

public class Helper {
    public static int obtenerNumeroCaracteresCadena(String frase) {
        return frase.length();
    }
    public static int obtenerNumeroVocalesCadena (String frase){
       int contadorVocales=0;

        for (int i =0; i <frase.length() ; i++) {
            char caracter = frase.toLowerCase().charAt(i);
            if (caracter=='a'||caracter=='e'||caracter=='i'||caracter=='o'||caracter=='u'||caracter=='á'||caracter=='é'
             ||caracter=='í'||caracter=='ó'||caracter=='ú'||caracter=='ü')
                     contadorVocales++;
            }

       return contadorVocales;
   }
    //public static
}
