public class OperadoresUnarios {
    static void main() {
        System.out.println("*** Operadrores Unarios ***");
        int a = 3, b = -2, resultado;
        var c = true;

        // Operador Unario +
        resultado = +a;
        System.out.println("resultado +a = " + resultado);

        // Operador Unario -
        resultado = -a;
        System.out.println("resultado -a = " + resultado);

        // Operadores Unarios incremento/decremento
        // Pre-incremento
       a = 3;
        resultado = ++a; //Primeiro se incrementa el valor
        System.out.println("resultado ++a = " + resultado);
        System.out.println("a se incremento = " + a);
        a = 3;
        resultado = a++; // Primeiro se usa el valor y despues se incrementa
        System.out.println("resultado a++ = " + resultado);
        System.out.println("a en este momento se incrementa = " + a);

        // Pre incremeto
        b = -2;
        resultado = --b; // Primeiro se incrementa y despues se usa el valor
        System.out.println("resultado = --b " + resultado);
        System.out.println("b ya se decremento = " + b);

        // Post-decremento
        b = -2;
        resultado = b--; // Primeiro se usa el valor, y despues e incrementa
        System.out.println("resultado = b-- " + resultado);
    }
}
