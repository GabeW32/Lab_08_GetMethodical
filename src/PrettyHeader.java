public class PrettyHeader {

    public static void prettyHeader(String msg) {
        final int WIDTH = 60;

        // Print top border
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Calculate how much space remains after adding message and side stars (6 total)
        int totalSpaces = WIDTH - 6 - msg.length();
        int leftSpaces = totalSpaces / 2;
        int rightSpaces = totalSpaces - leftSpaces;

        // Print middle line
        System.out.print("***");
        for (int i = 0; i < leftSpaces; i++) System.out.print(" ");
        System.out.print(msg);
        for (int i = 0; i < rightSpaces; i++) System.out.print(" ");
        System.out.println("***");

        // Print bottom border
        for (int i = 0; i < WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        prettyHeader("Welcome to Java!");
    }
}
