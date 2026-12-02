import java.util.*;
public class Form {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter Your Name:");
        String name = in.nextLine();

        System.out.println("");

        System.out.println("Enter Your Age:");
        int age = in.nextInt();

        System.out.println("");
        
        System.out.println("Enter Your Gender (M/F):");
        char gender = in.next().charAt(0);

        System.out.println("");

        System.out.println("Enter Your Email:");
        String email = in.next();

        System.out.println("");

        System.out.println("Enter Your Phone Number:");
        long phone = in.nextLong();

        System.out.println("");

        System.out.println("Enter Your Address:");
        String address = in.nextLine();

        System.out.println("");

        System.out.println("\n--- Form Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        if (gender == 'M' || gender == 'm') {
            System.out.println("Gender: Male");
        } else if (gender == 'F' || gender == 'f') {
            System.out.println("Gender: Female");
        } else {
            System.out.println("Gender: Other");
        }
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phone);   
        System.out.println("Address: " + address);
    }
}
