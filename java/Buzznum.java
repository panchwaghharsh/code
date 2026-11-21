import java.util.*;
public class Buzznum {
    public static final String BOLD_ITALIC = "\033[1;3m";
    public static final String RESET = "\033[0m";
    public static void main(String[] args) {
        System.out.println("(\"" + BOLD_ITALIC+ "Buzz Number mean that a number which is divisible by 7 and its last number or the number which is on one\'s place is 7." + RESET + "\")\n");
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number to check that if it is a Buzz Number or not");
        int b =in.nextInt();

        if(b % 7 == 0 || b % 10 == 7){
            System.out.println("You have Entered a buzz number");
        }else{

        }
    }
}
