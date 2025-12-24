import java.util.Scanner;

public class shoppingcart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        float cost;
        float result;
        int items;
        String name;
        String unit;
        System.out.println("What unit of money are you using?");
        unit = scanner.nextLine();
        System.out.println("What are you getting?");
        name = scanner.nextLine();
        System.out.println("How much " + unit + " is each one of " + name + "?");
        cost = scanner.nextFloat();
        System.out.println("How much are you getting?");
        items = scanner.nextInt();

        result = cost * items;

        System.out.println("The total cost is: " + result + unit);


    }
}
