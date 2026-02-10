import java.util.Scanner;

public class www {
    public static void main (String [] args){
        Scanner in = new Scanner(System. in);
        int n = in.nextInt();
       int  num= printTable(n);
        System.out.println(num);
        n=in.nextInt(n);
        System.out.println("enter the number");



    }
    static int printTable(int n){
        for (int i=1; i<=12; i++){
            if (n<1 ||n>12){
                System.out.println("it is not btn 12 and 1");
            }else {
                System.out.println("it is  between 1 and 12");
            }
            Scanner number =new Scanner(System.in);
            n =number.nextInt();


        }
        return n;
    }
}
