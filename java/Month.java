import java.util.*;
public class Month {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);   
        System.out.println("Enter any month to give the dates of that month");
        String m = in.next();

        switch (m) {
            case "January":
            case "March":
            case "May":
            case "July":
            case "August":
            case "October":
            case "December":
                System.out.println(m+" month have 31 days");
                break;
            case "April":
            case "June":
            case "September":
            case "November":
                System.out.println(m+" month have 30 days");
                break;
            case "February":
                System.out.println(m+" month have 28 days");
                break;
            default:
                System.out.println("Enter a vald Month name");
                break;
        }
    }
}
