public class Test {
    public static void main(String[] args) {
        System.out.println("The Dice is Rolled");
        double a = (Math.random()) * 5.5 ;

        if(a > 5){
            System.out.println("Great! You got 6");
        }else if (a > 4){
            System.out.println("You got 5!");
        }else if (a > 3){
            System.out.println("You got 4!");
        }else if (a > 2){
            System.out.println("You got 3!");
        }else if (a > 1){
            System.out.println("You got 2!");
        }else {
            System.out.println("You got 1!");
        }
    }
}
