public class OperadoresAsignacion {
    static void main() {
        System.out.println("*** Operadores de Asignacion ***");
        // Asignacion =
        var miNumero = 10;
        int miNumero2;
        miNumero2 = 15;
        // signacion compuesta
        // +=
        miNumero += 5; // miNumero = miNumero + 5;
        System.out.println("miNumero2 = " + miNumero2);

        // -=, *=, /= y %=
        miNumero *= 2; // miNumero = miNumero * 2 -> 30
        System.out.println("miNumero = " + miNumero);

        // Asignacion e variables multiples
        int a = 10, b = 15, c = 20;
        System.out.println("a = %d, b = %d, c = %d");
    }
}
