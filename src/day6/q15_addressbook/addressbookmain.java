import java.util.HashMap;
import java.util.Scanner;
public class addressbookmain{
  public static contactperson getcontactdetails(Scanner scanner){
    System.out.println("enter first name:");
    String firstname=scanner.nextLine();
    System.out.println("enter last name:");
    String lastname=scanner.nextLine();
    System.out.println("enter address:");
    String address=scanner.nextLine();
    System.out.println("enter city:");
    String city=scanner.nextLine();
    System.out.println("enter state:");
    String state=scanner.nextLine();
    System.out.println("enter zip:");
    String zip=scanner.nextLine();
    System.out.println("enter phone number:");
    String phonenumber=scanner.nextLine();
    System.out.println("enter email:");
    String email=scanner.nextLine();
    return new contactperson(firstname,lastname,address,city,state,zip,phonenumber,email);
  }
  public static void main(String[] args){
    System.out.println("welcome to address book program");
    Scanner scanner=new Scanner(System.in);
    HashMap<String,addressbook> addressbooks=new HashMap<String,addressbook>();
    addressbook currentbook=null;
    while(true){
      System.out.println("enter your choice:");
      System.out.println("1 add address book");
      System.out.println("2 select address book");
      System.out.println("3 add contact");
      System.out.println("4 edit contact");
      System.out.println("5 delete contact");
      System.out.println("6 display contacts");
      System.out.println("7 display address books");
      System.out.println("8 exit");
      int choice=scanner.nextInt();
      scanner.nextLine();
      if(choice==1){
        System.out.println("enter address book name:");
        String bookname=scanner.nextLine();
        if(addressbooks.containsKey(bookname)){
          System.out.println("address book already exists");
        }else{
          currentbook=new addressbook();
          addressbooks.put(bookname,currentbook);
          System.out.println("address book added");
        }
      }else if(choice==2){
        System.out.println("enter address book name:");
        String bookname=scanner.nextLine();
        currentbook=addressbooks.get(bookname);
        if(currentbook==null){
          System.out.println("address book not found");
        }else{
          System.out.println("address book selected");
        }
      }else if(choice==3){
        if(currentbook==null){
          System.out.println("please select an address book first");
        }else{
          contactperson person=getcontactdetails(scanner);
          currentbook.addcontact(person);
          System.out.println("contact added");
        }
      }else if(choice==4){
        if(currentbook==null){
          System.out.println("please select an address book first");
        }else{
          System.out.println("enter first name to edit:");
          String name=scanner.nextLine();
          contactperson newperson=getcontactdetails(scanner);
          currentbook.editcontact(name,newperson);
        }
      }else if(choice==5){
        if(currentbook==null){
          System.out.println("please select an address book first");
        }else{
          System.out.println("enter first name to delete:");
          String name=scanner.nextLine();
          currentbook.deletecontact(name);
        }
      }else if(choice==6){
        if(currentbook==null){
          System.out.println("please select an address book first");
        }else{
          currentbook.displaycontacts();
        }
      }else if(choice==7){
        if(addressbooks.isEmpty()){
          System.out.println("no address books found");
        }else{
          System.out.println("address books:");
          for(String bookname:addressbooks.keySet()){
            System.out.println(bookname);
          }
        }
      }else if(choice==8){
        System.out.println("program ended");
        break;
      }else{
        System.out.println("invalid choice");
      }
    }
  }
}
