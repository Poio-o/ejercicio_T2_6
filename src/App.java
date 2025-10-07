public class App {
    public static void main(String[] args) throws Exception {

        float base = 22.75f;
        System.out.printf("%-25s%5.2f%n", "Base imponible", base);
        System.out.printf("%-25s%5.2f%n", "IVA", 4.78);
        System.out.println("------------------------------");
        System.out.printf("%-25s%5.2f%n", "Total", base + 4.78);
    }
}
