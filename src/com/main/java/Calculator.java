import java.util.Scanner;

public class Calculator {

    public void srqt(){

    }
    public void main(String[] args) {
        /**
         * create a calculator from scratch and add any features relayed to it in the future
         * 1.
         * 2.
         * ***/

        System.out.println("*******************Calculator*********************");
        Scanner scan=new Scanner(System.in);
        System.out.println("Choose your operator (/,*,-,+):");
        char operator=0;

        int x= scan.nextInt();
        System.out.println("please insert the first number:");
        int y= scan.nextInt();
        int result=0;
        System.out.println("Please insert the second number");
        if(operator=='+'){
            return x+y;
        } else if (operator=='-') {
            return x-y;
        } else if (operator=='*') {
            return x*y;
        } else if (operator=='/') {
            return x/y;
        }else {
            System.out.println("Please choose an existing operator");
        }

    }
}
