import java.util.Scanner;


    public class Maximum {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a string: ");
            String str = sc.nextLine();


            str = str.toLowerCase();

            int[] freq = new int[256];
            int maxFreq = 0;
            char maxChar = ' ';


            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (ch != ' ') {
                    freq[ch]++;

                    if (freq[ch] > maxFreq) {
                        maxFreq = freq[ch];
                        maxChar = ch;
                    }
                }
            }


            if (maxFreq > 0) {
                System.out.println("The maximum occurring character is '" + maxChar + "' with frequency: " + maxFreq);
            } else {
                System.out.println("No valid characters found in the string.");
            }

            sc.close();
        }
    }

