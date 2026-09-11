import java.util.*;
public class Toss {
    public static void main(String[] args) {
        System.out.println("Coin has went up");

        double a = (Math.random())*2;
        if (a > 1){
            System.out.println("It is Heads!");
        }else{
            System.out.println("It is Tails!");
        }
    }
}
