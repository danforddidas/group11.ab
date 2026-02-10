import java.util.Scanner;

public class diana {
    public static void main (String [] arg){
        Scanner in =new Scanner(System.in);
        int result =playGuessingGame(10);
        int x =in.nextInt();
        System.out.println(result);


    }
    static int playGuessingGame(int num){
        Scanner in = new Scanner(System.in);
        int guess=0;
        int target=1;

        while (guess!=target){
            System.out.println("guess number {1-10}");
        }
        if (guess>target){
            System.out.println("Too high");

        } else if (guess<target){
            System.out.println("too low ");
        }else
            System.out.println("you won");
        return  num;

        }
    }

