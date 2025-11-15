import java.util.Scanner;



    public class SSMDR {
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int num1=sc.nextInt();
            int num2=sc.nextInt();
            int sum=num1+num2;
            int difference=num1-num2;
            int product=num1*num2;
            System.out.println("Sum:"+sum);
            System.out.println("Difference:"+difference);
            System.out.println("Product:"+product);
            if(num2!=0){
                int quotient=num1/num2;
                int remainder=num1%num2;
                System.out.println("quotient:"+quotient);
                System.out.println("remainder:"+remainder);
            }else{
                System.out.println("division and remainder cannot be calculated as the second number is 0");
            }
            sc.close();
        }
    }


