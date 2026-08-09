// Task 3 : Console-based Library management system

package Level3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Book
{
    public String BookID;
    public String Title;
    public String Author;

    public Book(String a, String b, String c)
    {
        this.BookID = a;
        this.Title = b;
        this.Author = c;
    }

    // Getter methods of Book class
    public String getBookID()
    {
        return this.BookID;
    }

    public String getTitle()
    {
        return this.Title;
    }

    public String getAuthor()
    {
        return this.Author;
    }

    public String toString()
    {
        return "Book ID : "+BookID+" | "+"Book Title : "+Title+" | "+"Book Author : "+Author;
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////

class Student
{
    public String StdID;
    public String Name;
    public String BookName;

    public Student(String a, String b, String c)
    {
        this.StdID = a;
        this.Name = b;
        this.BookName = c;
    }

    // Getter methods of Student class
    public String getStdID()
    {
        return this.StdID;
    }

    public String getName()
    {
        return this.Name;
    }

    public String getBookName()
    {
        return this.BookName;
    }

    // Inherited from Object class in java.simplifies printing with returning textual representation
    public String toString()
    {
        return "Student ID : "+StdID+" | "+"Student name : "+Name+"Name of borrowed book : "+BookName;
    }

}

///////////////////////////////////////////////////////////////////////////////////////////////

class Library
{
    Scanner sobj = new Scanner(System.in);

    // To store data of Book class
    ArrayList<Book> BookData = new ArrayList<>();

    // To store data of Student class
    ArrayList<Student> StudentData = new ArrayList<>();

    // Inserting data of Book
    public void InsertBook()
    {
        System.out.println("----Please enter following details----");

        System.out.println("Enter Book id : ");
        String id = sobj.next();

        sobj.nextLine();

        System.out.println("Enter book title : ");
        String title = sobj.nextLine();

        System.out.println("Enter author name : ");
        String author = sobj.nextLine();

        Book bobj = new Book(id, title, author);

        // Adding data to arraylist
        BookData.add(bobj);

        System.out.println("Information added successfully");
        System.out.println("--------------------------------------");
                
             
    }

    // Displaying Book data
    public void DisplayBook()
    {
        System.out.println("----------------------------------------");

        for(Book b : BookData)
        {
            System.out.println(b);
        }

        System.out.println("Information displayed successfully");
        System.out.println("----------------------------------------");

    }

    // Borrowing book from library
    public void BorrowBook()
    {
        System.out.println("Enter book name you want to borrow : ");
        String bkname = sobj.nextLine();

        // // To go through the arraylist one by one item
        Iterator<Book> iobj = BookData.iterator();
        
        while(iobj.hasNext()) // Checks next item anf moves forward
        {   
            Book bobj = iobj.next(); // Stores next item

            if(bobj.getTitle().equalsIgnoreCase(bkname))  // If book title is same as user input
            {
                System.out.println("Book is available. Please fill the following details to proceed");

                System.out.println("---------------------------------------------------------------");

                System.out.println("Enter your student id : ");
                String id  = sobj.next();

                sobj.nextLine();

                System.out.println("Enter your name : ");
                String stdname = sobj.nextLine();

                Student stobj = new Student(id, stdname, bkname);

                // Adding data to Student arraylist
                StudentData.add(stobj);

                System.out.println("Here is your details : ");

                System.out.println("---------------------------------------------------------------");

                for(Student s : StudentData)
                {
                    System.out.println(s);
                }

                System.out.println("You can borrow a book now.");
                System.out.println("---------------------------------------------------------------");
            
            }
            else
            {
                System.out.println("No such book available in the library");
            }
        }
    }

    // Displaying Student data
    public void DisplayStudent()
    {
        if(!StudentData.isEmpty())
        {  
            System.out.println("-------List of students-------");
            for(Student s : StudentData)
            {
                System.out.println(s);
            }

            System.out.println("------------------------------");
        }
        else
        {
            System.out.println("There are no students who borrowed book");
        }
    }

    // Returning book to library
    public void ReturnBook()
    {
        System.out.println("-------------------------------------------------");

        System.out.println("Enter student id : ");
        String id = sobj.next();

        Iterator<Student> iobj = StudentData.iterator();
        
        while(iobj.hasNext())
        {   
            Student stobj = iobj.next();

            if(stobj.getStdID().equals(id))
            {
                iobj.remove();

                System.out.println("Book Returned successfully");

                System.out.println("-------------------------------------------------");
            }
        }
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////

public class Task3 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        Library lobj = new Library();

        System.out.println("-----------------------------------------------------------------");
        System.out.println("--------------------Library Management System--------------------");
        System.out.println("-----------------------------------------------------------------");

        int iChoice = 0;

        // Choices menu 
        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Add new Book");
            System.out.println("2 : Display all Books");
            System.out.println("3 : Borrow a Book");
            System.out.println("4 : Display list of students who borrowed book");
            System.out.println("5 : Return a book");
            System.out.println("6 : Exit");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                case 1 : lobj.InsertBook();
                         break;

                case 2 : lobj.DisplayBook();
                         break;

                case 3 : lobj.BorrowBook();
                         break;

                case 4 : lobj.DisplayStudent();
                         break;

                case 5 : lobj.ReturnBook();
                         break;

                case 6 : System.out.println("------------------------------------------------------------");
                         System.out.println("--------------------Thank you for using---------------------");
                         System.out.println("------------------------------------------------------------");
                         break;

                default : System.out.println("Please enter valid option");
                          break;
            }

        }
        while(iChoice != 6);
        
    }
    
}
