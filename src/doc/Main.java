package doc;
import java.util.Scanner;
public class Main {
    static void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Introduce una frase");
    String frase = scanner.nextLine();
    int nCaracteres =Helper.obtenerNumeroCaracteresCadena(frase);
        System.out.println("El numero de las caracteres es ; " + nCaracteres);
    int nVocales= Helper.obtenerNumeroVocalesCadena(frase);
        System.out.println("El numero de vocales que tiene la frase es : " + nVocales);
    }
}
