// Task 4 : Build a personal expense tracker with file storage

package Level2;

import java.util.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.io.*;

class ExpenseLog
{
    // Characteristics
    private LocalDate Date;
    private String Category;
    private double Amount;
    private String Description;

    public ExpenseLog(LocalDate a, String b, double c, String d)
    {
        this.Date = a;
        this.Category = b;
        this.Amount = c;
        this.Description = d;
    }

    // Getter methods
    public LocalDate getDate()
    {
        return this.Date;
    }

    public String getCategory()
    {
        return this.Category;
    }

    public double getAmount()
    {
        return Amount;
    }

    public String getDescription()
    {
        return Description;
    }

    // To display data in textual representation
    @Override
    public String toString()
    {
        return Date+" | "+Category+" | "+Amount+" | "+Description;
    }
}


class ExpenseTracker
{
    // To store data
    ArrayList<ExpenseLog> Database = new ArrayList<ExpenseLog>();

    // To insert data into arraylist
    public void InsertLog()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-----------------------------------------------------------------");
        System.out.println("-----------------Enter the following deatails--------------------");
        System.out.println("-----------------------------------------------------------------");

        LocalDate Dateobj = LocalDate.now();

        System.out.println("Enter category of expense like HOME RENT/TRAVEL/FOOD/GROCERY/SKINCARE/HOME DECOR/TOILATORY : ");
        String Category = sobj.nextLine();

        System.out.println("Enter Amount spend : ");
        Double Amount = sobj.nextDouble();

        sobj.nextLine();

        System.out.println("Enter Note if any : ");
        String Note = sobj.nextLine();

        ExpenseLog lobj = new ExpenseLog(Dateobj,Category,Amount,Note);

        // Adding data to arraylist
        Database.add(lobj);

        System.out.println("Log inserted successfully");

    }

    // To display data from arraylist
    public void DisplayLog()
    {
        if(Database.isEmpty())
        {
            System.err.println("No records are there");
            return;
        }

        System.out.println("******************************************************************");

        for(ExpenseLog e : Database)
        {
            System.out.println(e);
        }

        System.out.println("******************************************************************");
    }

    // To convert data into csv file
    public void ExportCSV()
    {
        String file = "Expense.csv";
        
        // For writing data into csv file
        try(FileWriter fr = new FileWriter(file))
        {
            fr.write("Date,Category,Amount,Description\n");

            for(ExpenseLog e : Database)
            {
                // Writing data
                fr.write(e.getDate()+","
                            +e.getCategory().replace(","," ")+","
                            +e.getAmount()+","
                            +e.getDescription().replace(","," ")+"\n");
            }

            System.out.println("Logs exported successfully");

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    // To display data by summary
    public void SummaryByDate()
    {
        System.out.println("------------------------------------------------------------");

        if(Database.isEmpty())
        {
            System.out.println("Nothing to display as database is empty");
            System.out.println("------------------------------------------------------------");

            return;
        }

        System.out.println("Summary by date from expense tracker");
        System.out.println("------------------------------------------------------------");

        // For storing data in keyset
        TreeMap <LocalDate,Double>tobj = new TreeMap<LocalDate,Double>();

        LocalDate lobj = null;
        double d = 0.0, old = 0.0;

        for(ExpenseLog e : Database)
        {
            lobj = e.getDate();
            d = e.getAmount();

            if(tobj.containsKey(lobj))
            {
                old = tobj.get(lobj);
                tobj.put(lobj,d+old);
            }
            else
            {
                tobj.put(lobj,d);
            }
        }

        // Display the details as per date
        for(LocalDate l : tobj.keySet())
        {
            System.out.println("Date : "+l+" Total expense : "+tobj.get(l));
        }

        System.out.println("------------------------------------------------------------");
    }
}

public class Task4 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        ExpenseTracker eobj = new ExpenseTracker();

        System.out.println("-----------------------------------------------------------------");
        System.out.println("-------------Welcome to your Personal Expense Tracker------------");
        System.out.println("-----------------------------------------------------------------");

        int iChoice = 0;

        do
        {
            // Choices
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new expense log");
            System.out.println("2 : View all expense log");
            System.out.println("3 : Export expense log to CSV file");
            System.out.println("4 : Summary of expense log by date");
            System.out.println("5 : Exit the application");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                // Insert new expense log
                case 1 : eobj.InsertLog();
                         break;

                // View all expense log
                case 2 : eobj.DisplayLog();
                         break;

                // Export expense log to CSV file
                case 3 : eobj.ExportCSV();
                         break;

                // Summary of expense log by date
                case 4 : eobj.SummaryByDate();
                         break;

                // Exit the application
                case 5 : System.out.println("------------------------------------------------------------");
                         System.out.println("---------Thank you for using our Expense Tracker------------");
                         System.out.println("------------------------------------------------------------");
                         break;

                default : System.out.println("Please enter valid option");
                          break;
            }

        }
        while(iChoice != 5);

    }
    
}
