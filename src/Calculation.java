public class Calculation {
    static int choice;
    static double a;
    static double b;
    static double result;

    public static void menu() {

        System.out.println("""
                ================================
                         CALCULATOR MENU
                ================================
                1. Addition
                2. Subtraction
                3. Multiplication
                4. Division
                --------------------------------
                0. Exit Program
                ================================
                """);
        System.out.print("Please enter your choice: ");
        choice = Main.scanner.nextInt();
        while (choice != 0){

            switch (choice) {
                case 1:
                    addition();
                    break;
                case 2:
                    subtraction();
                    break;
                case 3:
                    multiply();
                    break;
                case 4:
                    division();
                    break;
                case 0:
                    System.out.println("Goodbye! See you soon...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    menu();
                    break;
            }
        }

    }

    static void addition() {

        System.out.println("""
    ================================
            Enter the Numbers
    ================================

    (To exit, write 'Exit')
    """);
        System.out.print("a = ");
        a = Main.scanner.nextDouble();
        System.out.print("b = ");
        b = Main.scanner.nextDouble();

        result = a + b;

        System.out.println("\nResult: " + result);
        menu();
    }

    static void subtraction() {

        System.out.println("""
    ================================
            Enter the Numbers
    ================================

    (To exit, write 'Exit')
    """);

        System.out.print("a = ");
        a = Main.scanner.nextDouble();
        System.out.print("b = ");
        b = Main.scanner.nextDouble();

        result = a - b;

        System.out.println("Result: " + result);
        menu();
    }

    static void multiply() {
        System.out.println("""
    ================================
            Enter the Numbers
    ================================

    (To exit, write 'Exit')
    """);

        System.out.print("a = ");
        a = Main.scanner.nextDouble();
        System.out.print("b = ");
        b = Main.scanner.nextDouble();

        result = a * b;

        System.out.println("Result: " + result);
        menu();
    }

    static void division() {
        System.out.println("""
    ================================
            Enter the Numbers
    ================================

    (To exit, write 'Exit')
    """);

        System.out.print("a = ");
        a = Main.scanner.nextDouble();
        System.out.print("b = ");
        b = Main.scanner.nextDouble();

        result = a / b;

        System.out.println("Result: " + result);
        menu();
    }
}
