public class Factura {
public class ConsoleColors {
    // Reset
    public static final String RESET = "\033[0m";  // Text Reset
    public static final String BLUE_BACKGROUND = "\033[44m";   // BLUE
}
    public static void main(String[] args) throws Exception {
        System.out.println(ConsoleColors.BLUE_BACKGROUND + "                                                                                                    " + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE_BACKGROUND + "                                                                                                    " + ConsoleColors.RESET);
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("Rojo Polo Paella Inc.");
        System.out.println("");
        System.out.println("Carretera Muelle 38");
        System.out.println("37531 Ávila, Ávila");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.printf("%-30s%-30s%-30s%10s%n", "FACTURAR A", "ENVIAR A", "Nº DE FACTURA", "ES-001");
        System.out.println("");
        System.out.printf("%-30s%-30s%-30s%10s%n", "Leda Villareal", "Leda Villareal", "FECHA", "29.01.2019");
        System.out.printf("%-30s%-30s%-30s%10s%n", "Virgen Blanca 63", "Cercas Bajas 68", "Nº DE PEDIDO", "1703/2019");
        System.out.printf("%-30s%-30s%-30s%10s%n", "08759", "47300 Cádiz, Cádiz", "FECHA", "29.01.2019");
        System.err.printf("%60s%-30s%n", "", "VENCIMIENTO");
        System.out.println("");
        System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println("");
        System.out.printf("%-90s%10s%n", "Total Factura", "199,65 €");
        System.out.println("");
        System.out.println("────────────────────────────────────────────────────────────────────────────────────────────────────");
        System.out.println("");
        System.out.printf("%-10s%-52s%-28s%10s%n", "CANT.", "DESCRIPCIÓN", "PRECIO", "IMPORTE");
        System.out.printf("%-60s%1s%n", "", "UNITARIO");
        System.out.printf("%-10s%-52s%.2f%26s%.2f%n", "1", "Talla pequeña traje de luces rojo", 100.00, "", 100.00);
        System.out.printf("%-10s%-53s%.2f%27s%.2f%n", "2", "Mui grande churralita", 25.00, "", 50.00);
        System.out.printf("%-10s%-54s%.2f%27s%.2f%n", "3", "Equipaje de Fútbol", 5.00, "", 15.00);
        System.out.println("");
        System.out.printf("%68s%26s%.2f%n", "Subtotal", "", 168.00);
        System.out.printf("%68s%27s%.2f%n", "IVA 21.0%", "", 34.65);

    }
}
