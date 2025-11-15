import java.util.Scanner;


    public class Calculator {

        // Method 1: Add two integers
        int add(int a, int b) {
            return a + b;
        }

        // Method 2: Add three integers (overloaded method)
        int add(int a, int b, int c) {
            return a + b + c;
        }

        // Method 3: Add two double numbers (overloaded method)
        double add(double a, double b) {
            return a + b;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Calculator calc = new Calculator();

            System.out.print("Enter first integer: ");
            int x = sc.nextInt();
            System.out.print("Enter second integer: ");
            int y = sc.nextInt();
            System.out.println("Sum of two integers: " + calc.add(x, y));

            System.out.print("Enter third integer: ");
            int z = sc.nextInt();
            System.out.println("Sum of three integers: " + calc.add(x, y, z));

            System.out.print("Enter a double value: ");
            double p = sc.nextDouble();
            System.out.print("Enter another double value: ");
            double q = sc.nextDouble();
            System.out.println("Sum of two doubles: " + calc.add(p, q));
        }
    }
    
