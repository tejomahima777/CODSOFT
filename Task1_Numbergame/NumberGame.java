import java.util.Scanner;
import java.util.Random;

public class NumberGame
{
    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        char playagain;
        System.out.println("===============================================================================");
        System.out.println("                                GUESS THE NUMBER GAME                          ");
        System.out.println("===============================================================================");
        System.out.print("Enter your name: ");
        String username = sc.nextLine();
        int maxattempts = 7;
        System.out.println("Heyyy welcome to the GUESS THE NUMBER game, " + username +"!!");
        Thread.sleep(500);
        System.out.println("\nThe Computer is choosing a number");
        for(int i=0;i<3;i++)
        {
            Thread.sleep(300);
            System.out.println(".");
        }
        System.out.println();

        Thread.sleep(2000);
        System.out.println("Right, the computer has chosen a random number between 1 and 100.");

        Thread.sleep(2000);
        System.out.println("\nAre you ready to guess it?");

        Thread.sleep(2000);
        System.out.println("\nAlright " + username + ", let's start the game!");

        Thread.sleep(2000);
        System.out.println("\nSo you will have " + maxattempts + " attempts.");

        Thread.sleep(2000);
        System.out.println("\nGood Luck " + username + "!!");

        do{
        int targetnum = random.nextInt(100)+1;
        int guessednumber;
        int attempts=0;
        int score = 0;

        Thread.sleep(3000);
        System.out.println("\nGuess the number which computer has chosen between 1 and 100");

        while(true)
        {
            Thread.sleep(3000);
            System.out.print("\nGuess the number: ");
            guessednumber = sc.nextInt();
            if(guessednumber < 1 || guessednumber > 100)
            {
                System.out.println("Please enter a number between 1 and 100.");
                continue;
            }
            attempts++;

            if(guessednumber < targetnum)
            {
                System.out.println("Higher than " + guessednumber);
                System.out.println("Attempts left: " + (maxattempts-attempts));
            }
            else if(guessednumber > targetnum)
            {
                System.out.println("Lower than " + guessednumber);
                System.out.println("Attempts left: " + (maxattempts-attempts));
            }
            else
            {
                System.out.println("Wow Congratulations " + username + "!!!");
                System.out.println("You have guessed the correct number...");
                System.out.println("You have guessed in " + attempts + " attempts");
                score = (maxattempts - attempts + 1) * 10;
                System.out.println("Your Score is: " + score );
                break;
            }
            if(attempts >= maxattempts)
            {
                score=0;
                Thread.sleep(3000);
                System.out.println("\nOops, Game Over!!");
                System.out.println("You have used all " + maxattempts + " attempts..");
                System.out.println("The actual number was " + targetnum);
                System.out.println("Your Score is: " + score);
                break;
            }
        }
        System.out.print("\n Do you want to play again?(Y/N): ");
        playagain=sc.next().charAt(0);

    }while(playagain == 'Y' || playagain == 'y');
        System.out.print("\nThank you for playing, " + username + "!!");
        sc.close();
    } 
}