import java.util.Scanner;

public class addressbookmain {
    public static void main(String[] args) {
        System.out.println("welcome to address book program");
        Scanner scanner = new Scanner(System.in);
        addressbook book = new addressbook();

        while (true) {
            System.out.println("enter 1 to add contact");
            System.out.println("enter 2 to edit contact");
            System.out.println("enter 3 to delete contact");
            System.out.println("enter 4 to display contacts");
            System.out.println("enter 5 to exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("enter first name:");
                String firstname = scanner.nextLine();
                System.out.println("enter last name:");
                String lastname = scanner.nextLine();
                System.out.println("enter address:");
                String address = scanner.nextLine();
                System.out.println("enter city:");
                String city = scanner.nextLine();
                System.out.println("enter state:");
                String state = scanner.nextLine();
                System.out.println("enter zip:");
                String zip = scanner.nextLine();
                System.out.println("enter phone number:");
                String phonenumber = scanner.nextLine();
                System.out.println("enter email:");
                String email = scanner.nextLine();

                contactperson person = new contactperson(firstname, lastname, address, city, state, zip, phonenumber, email);
                book.addcontact(person);
            } else if (choice == 2) {
                System.out.println("enter first name to edit:");
                String name = scanner.nextLine();
                book.editcontact(name, scanner);
            } else if (choice == 3) {
                System.out.println("enter first name to delete:");
                String name = scanner.nextLine();
                book.deletecontact(name);
            } else if (choice == 4) {
                book.displaycontacts();
            } else if (choice == 5) {
                break;
            } else {
                System.out.println("invalid choice");
            }
        }

        scanner.close();
    }
}
