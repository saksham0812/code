import java.util.Scanner;


    import java.util.Scanner;

    public class Integers {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            int num3 = sc.nextInt();
            boolean abc = sc.nextBoolean();
            boolean result;
            if (abc) {
                result = num3 > num2;
            } else {
                result = (num2 > num1) && (num3 > num2);
            }
            System.out.println("result:" + result);
            sc.close();
        }
    }


