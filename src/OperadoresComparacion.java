public class OperadoresComparacion {
    static void main() {
        System.out.println("*** Operadores de Comparacion ***");
        int a = 3, b = 2;

        // Igualdad ==
        var resultado = a == b;
        System.out.println("resultado = " + resultado);

        // Distinto != b
        resultado = a != b;
        System.out.println("resultado a != b : " + resultado);

        // Mayor que
        resultado = a > b;
        System.out.println("resultado a > b :  " + resultado);

        // Mayor o igual
        resultado = a >= b;
        System.out.println("resultado a > b :  " + resultado);

        // Menor que
        resultado = a < b;
        System.out.println("resultado a < b :  " + resultado);

        // Menor o igual que
        resultado = a <= b;
        System.out.println("resultado a <= b  " + resultado);

    }
}
