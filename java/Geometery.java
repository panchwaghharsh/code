import java.util.*;

public class Geometery {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println("Enter Trian to prove a Triangle,Enter Rect to prove Rectangle:");
        String check = in.next();

        if (check.equalsIgnoreCase("Trian")) {
            System.out.println("      A      ");
            System.out.println("     /\\        ");
            System.out.println("    /  \\         ");
            System.out.println("   /    \\            ");
            System.out.println("  /      \\           ");
            System.out.println("C/________\\B          ");
            System.out.println("  ");

            System.out.println("Enter Three angles of Triangles(Press Enter after typing 1 angle):");
            double a = in.nextDouble();
            double b = in.nextDouble();
            double c = in.nextDouble();

            Triangle(a, b, c);
        } else if (check.equalsIgnoreCase("Rect")) {
            System.out.println("A____________B");
            System.out.println(" |           |");
            System.out.println(" |           |");
            System.out.println("D|___________|C");

            System.out.println("");

            System.out.println("Assuming all the angles are 90 degrees");
            System.out.println("Enter a AB,DC,AD and BC in this sequence(Press Enter after typing 1 side):");
            double AB = in.nextDouble();
            double DC = in.nextDouble();
            double AD = in.nextDouble();
            double BC = in.nextDouble();


            Rectangle(AB, DC, AD, BC);
        } else {
            System.out.println("Enter a valid value: That is Trian and Rect ");
        }
    }

    public static void Triangle(double a, double b, double c) {
        System.out.println("");
        if (a > 0 && b > 0 && c > 0) {
            if (a + b + c == 180) {
                if (a == b && b == c && c == a) {
                    System.out.println("The Triangle is an Equilateral triangle");
                } else if (a == b || b == c || c == a) {
                    System.out.println("The Triangles is an Isosceles triangle");
                    if (a == 90 || b == 90 || c == 90) {
                        System.out.println("");
                        System.out.println("The Triangle is Right triangle also");
                    }
                } else {
                    System.out.println("The triangle is a Scalene triangle");
                    if (a == 90 || b == 90 || c == 90) {
                        System.out.println("");
                        System.out.println("The Triangle is Right triangle also");
                    }
                }
            } else {
                System.out.println("It is not a triangle");
            }
        } else {
            System.out.println("It is not a triangle");
        }
    }

    public static void Rectangle(double AB, double DC, double AD, double BC) {
        if (AB == DC && DC == AD && AD == BC && BC == AB) {
            System.out.println("");
            System.out.println("It is a Square");
        } else if (AB == DC && AD == BC) {
            System.out.println("");
            System.out.println("It is a Rectangle");
        } else {
            System.out.println("It is not a Rectangle,");
        }
    }
}
