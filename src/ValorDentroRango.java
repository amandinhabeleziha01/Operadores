import java.util.Scanner;

public class ValorDentroRango {
    static void main() {
        System.out.println("*** Valor Dentro Rango ***");
        // Definimos dos limites
        final var MINIMO = 0;
        final var MAXIMO = 5;
        // Solicitar un valor entre 0 y 5
        System.out.println("Proporcionar un dato entre 0 y 5: ");
        var dato = Integer.parseInt(new Scanner(System.in).nextLine());
        // verificar se el dato esta dentro de rango
        var estrarDentroRango = dato >= MINIMO && dato <= MINIMO;
        System.out.println("estrarDentroRango = " + estrarDentroRango);
    }
}
