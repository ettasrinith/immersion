import java.util.ArrayList;
public class addressbook{
  ArrayList<contactperson> contactlist=new ArrayList<contactperson>();
  public void addcontact(contactperson person){
    contactlist.add(person);
  }
  public void editcontact(String name,contactperson newperson){
    for(contactperson person:contactlist){
      if(person.firstname.equalsIgnoreCase(name)){
        person.firstname=newperson.firstname;
        person.lastname=newperson.lastname;
        person.address=newperson.address;
        person.city=newperson.city;
        person.state=newperson.state;
        person.zip=newperson.zip;
        person.phonenumber=newperson.phonenumber;
        person.email=newperson.email;
        System.out.println("contact updated");
        return;
      }
    }
    System.out.println("contact not found");
  }
  public void deletecontact(String name){
    for(contactperson person:contactlist){
      if(person.firstname.equalsIgnoreCase(name)){
        contactlist.remove(person);
        System.out.println("contact deleted");
        return;
      }
    }
    System.out.println("contact not found");
  }
  public void displaycontacts(){
    if(contactlist.isEmpty()){
      System.out.println("no contacts found");
      return;
    }
    for(contactperson person:contactlist){
      System.out.println("first name: "+person.firstname);
      System.out.println("last name: "+person.lastname);
      System.out.println("address: "+person.address);
      System.out.println("city: "+person.city);
      System.out.println("state: "+person.state);
      System.out.println("zip: "+person.zip);
      System.out.println("phone number: "+person.phonenumber);
      System.out.println("email: "+person.email);
    }
  }
}
