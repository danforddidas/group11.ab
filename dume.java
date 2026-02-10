import java.util.Scanner;

public class dume {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        char operator;
        double  a,b;


        System.out.print("1.add\n 2.sub\n 3.multply\n 4.division\n");

        System.out.println("enter the operator");
        double x = n.nextDouble();
        System.out.print("enter the first number\n ");
       a =n.nextDouble();
        System.out.print("enter the second number ");
        char op =n.next().charAt(0);
         b =n.nextDouble();
         operator =n.next().charAt(0);
       double s = (double) calculate(a,b,operator);




    }
    static double calculate (double a, double b, char operators){
        double result = (double) calculate(a,b,operators);
        String operator = String.valueOf(0);
        switch (operator )
        {
                case "+":
                return a+b;

            case "-":
                return a-b;

            case "*":
                return a*b;
            case "/":
                return a/b;



        }
        return result;
    }
}




