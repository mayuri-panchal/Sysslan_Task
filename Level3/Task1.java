// Task 1 : Contact management system using Classes and ArrayLists

package Level3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class ContactLog
{
    // Characteristics
    private String name;
    private String phone;
    private String email;

    public ContactLog(String a, String b, String c)
    {
        this.name = a;
        this.phone = b;
        this.email = c;
    }

    // Getter methods
    public String getName()
    {
        return this.name;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getEmail()
    {
        return this.email;
    }

    // Inherited from Object class in java.simplifies printing with returning textual representation
    public String toString()
    {
        return "Name : "+name+" | "+"Phone number : "+phone+" | "+"Email id : "+email;
    }
}

class Contact
{
    Scanner sobj = new Scanner(System.in);

    // To store data
    ArrayList<ContactLog> Data = new ArrayList<>();

    // To add data to arraylist
    public void InsertLog()
    {
        System.out.println("--------Enter following details-------");

        System.out.println("Enter name of a person : ");
        String name = sobj.nextLine();

        System.out.println("Enter phone number(Number should be of 10 digits e.g. 65434XXXXX) :");
        String phone = sobj.next();

        sobj.nextLine(); // To stop cursor for taking next input

        System.out.println("Enter email id(e.g.collegecareer@yahoo.in) :");
        String email = sobj.next();

        // Validation for mail id and phone number
        if(phone.matches("^\\d{10}$") && email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"))
        {
            ContactLog cobj = new ContactLog(name, phone, email);

            Data.add(cobj); // Adding data to arraylist

            System.out.println("Details added successfully...");

            System.out.println("--------------------------------------");
        }
        else
        {
            System.out.println("Invalid data!!Check your added details once");
            return;
        }

    }

    // Displaying records
    public void DisplayLog()
    {
        if(Data.isEmpty())
        {
            System.out.println("There is no data found");
            return;
        }

        System.out.println("-------Following are the details-------");

        for(ContactLog c : Data)
        {
            System.out.println(c);
        }

        System.out.println("Data displayed successfully...");
        System.out.println("--------------------------------------");
    }

    // Searching by name
    public void SearchLog()
    {
        System.out.println("Enter name whom you want to search");
        String name = sobj.nextLine();

        for(ContactLog c : Data)
        {
            if(c.getName().equalsIgnoreCase(name))
            {
                System.out.println("-----------Following are the details-----------");
                System.out.println("Name : "+c.getName()+"\n" +"Email : "+c.getEmail()+"\n"+"Phone number : "+c.getPhone());
                System.out.println("-----------------------------------------------");
            }
        }
    }

    // Deleting records by number
    public void DeleteLog()
    {
        System.out.println("Enter phone number for which you want to delete record :");
        String phone = sobj.next();

        // To go through the arraylist one by one item
        Iterator<ContactLog> iobj = Data.iterator();

        while(iobj.hasNext()) // Checks next item anf moves forward
        {
            ContactLog cobj = iobj.next(); // Stores next item

            if(cobj.getPhone().equals(phone))
            {
                iobj.remove();
                System.out.println("Entry deleted successfully....");
                return;
            }
        }
    }
       
}

class Task1 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        Contact cobj = new Contact();

        System.out.println("-----------------------------------------------------------------");
        System.out.println("--------------------Contact Management System--------------------");
        System.out.println("-----------------------------------------------------------------");

        int iChoice = 0;

        // Choices menu 
        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Add new Contact");
            System.out.println("2 : View all contacts");
            System.out.println("3 : Search contact phone number or email");
            System.out.println("4 : Delete contact");
            System.out.println("5 : Exit the application");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                case 1 : cobj.InsertLog();
                         break;

                case 2 : cobj.DisplayLog();
                         break;

                case 3 : cobj.SearchLog();
                         break;

                case 4 : cobj.DeleteLog();
                         break;

                case 5 : System.out.println("------------------------------------------------------------");
                         System.out.println("--------------------Thank you for using---------------------");
                         System.out.println("------------------------------------------------------------");
                         break;

                default : System.out.println("Please enter valid option");
                          break;
            }

        }
        while(iChoice != 5);
        
    }
}
