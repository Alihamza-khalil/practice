import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("===== Inventory Management System =====");
        String choice;
        do {
            System.out.println("1. Add Product. ");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Display Total Stock Value");
            System.out.println("5. Exit");
            choice = in.nextLine();


        }
    }
}