import java.util.Scanner;
import java.util.Random;

public class Lesson22 {

    public static void main(String[]args){
        // NUMBER GUESSING GAME


        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts=0;
        int min = 1;
        int max = 100;
        int randomNumber = random.nextInt(min,max+1);

        System.out.println("Number guessing game");
        System.out.printf("Guess a number between %d-%d\n",min,max);

        do{

            System.out.print("Enter a guess:  ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < randomNumber){

                System.out.println("Low Try again");
             }
             else if(guess> randomNumber){

                System.out.println(" High Try again");
                System.out.println("The number of attempts:  " + attempts);
             }
        }while(guess != randomNumber);

        System.out.println("Correct Guess");
        System.out.println("The no. of attempts:  "+attempts);


            scanner.close();
    }
    
}
