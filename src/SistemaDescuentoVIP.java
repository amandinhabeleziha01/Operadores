import java.util.Scanner;

public class SistemaDescuentoVIP {
    static void main() {
        System.out.println("*** Sistema Descuento VIP ***");
        final var NO_PRODUCTOS_DESCUENTO = 10;
        var consola = new Scanner(System.in);

        System.out.println("cuantos productos compraste hoy? ");
        var cantidaddproductos = Integer.parseInt(consola.nextLine());

        System.out.println("Tienes la menbresia de la tienda (true/false)? ");
        var tienesMembresia = Boolean.getBoolean(consola.nextLine());

        var esElegibleDescuento =
                cantidaddproductos >= NO_PRODUCTOS_DESCUENTO && tienesMembresia;

        System.out.println("Tienes acceso al descuento VIP ? " + esElegibleDescuento);
    }
}
