import java.util.Scanner;
public class guessNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("You have 10 chances to guess a right number");
        System.out.println("Enter your guessed number between 0-100");
        int n = sc.nextInt();

        int count = 0;
        int gen_no = (int) (Math.random() * 100);
        while (count <= 10) {

            if (n == gen_no) {
                if (count == 1)
                    System.out.println("WOOHHHHHH....! you guessed it right in 1st attempt");

                else
                    System.out.println("You guessed it right in " + count + " attempts");
                break;
            } else if (n > gen_no) {
                System.out.println("You guess is high");
                count++;
                System.out.println("Enter you guessed number");
                n = sc.nextInt();
            } else if (n < gen_no) {
                System.out.println("You guess is low");
                count++;
                System.out.println("Enter you guessed number");
                n = sc.nextInt();
            }
        }
        if (n != gen_no)
            System.out.println("You Failed");
        sc.close();
    }

}