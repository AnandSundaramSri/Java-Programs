import java.util.*;
public class Calculator{
    public static void main(String[]args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number:");
int x = sc.nextInt();
System.out.println("select an operation(+, -, /, *, %)");
char a = sc.next().charAt(0);
System.out.println("Enter another number:");
int y = sc.nextInt();
System.out.println("Result is:");
switch (a) {
        case '+':System.out.println(x+y);
        break;
        case '-':System.out.println(x-y);
        break;
        case '*':System.out.println(x*y);
        break;
        case '/':
        if(y == 0){
            System.out.println("Can't divide by zero");
        }else{
            System.out.println(x/y);
        }
        break;
        case '%':
        if(y == 0){
            System.out.println("can't do modulo with zero");
        }
        else{
            System.out.println(x%y);
        }
        break;

       default:System.out.println("You have selected an invalid operation");
        break;
}


    }
}