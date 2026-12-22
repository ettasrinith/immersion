import java.util.ArrayList;
import java.util.Scanner;

class addressbook {
    ArrayList<contactperson> contactlist = new ArrayList<>();

    void addcontact(contactperson person) {
        contactlist.add(person);
        System.out.println("contact added");
    }

    void displaycontacts() {
        if (contactlist.isEmpty()) {
            System.out.println("no contacts found");
            return;
        }
        for (contactperson person : contactlist) {
            System.out.println("first name: " + person.firstname);
            System.out.println("last name: " + person.lastname);
            System.out.println("address: " + person.address);
            System.out.println("city: " + person.city);
            System.out.println("state: " + person.state);
            System.out.println("zip: " + person.zip);
            System.out.println("phone number: " + person.phonenumber);
            System.out.println("email: " + person.email);
            System.out.println("-----");
        }
    }

    void editcontact(String name, Scanner scanner) {
        for (contactperson person : contactlist) {
            if (person.firstname.equalsIgnoreCase(name)) {
                System.out.println("enter new first name:");
                person.firstname = scanner.nextLine();
                System.out.println("enter new last name:");
                person.lastname = scanner.nextLine();
                System.out.println("enter new address:");
                person.address = scanner.nextLine();
                System.out.println("enter new city:");
                person.city = scanner.nextLine();
                System.out.println("enter new state:");
                person.state = scanner.nextLine();
                System.out.println("enter new zip:");
                person.zip = scanner.nextLine();
                System.out.println("enter new phone number:");
                person.phonenumber = scanner.nextLine();
                System.out.println("enter new email:");
                person.email = scanner.nextLine();
                System.out.println("contact updated");
                return;
            }
        }
        System.out.println("contact not found");
    }

    void deletecontact(String name) {
        for (contactperson person : contactlist) {
            if (person.firstname.equalsIgnoreCase(name)) {
                contactlist.remove(person);
                System.out.println("contact deleted");
                return;
            }
        }
        System.out.println("contact not found");
    }
}
