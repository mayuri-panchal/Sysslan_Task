// Task 2 : Student Record System with file based persistence

package Level3;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
import java.io.*;

class Student
{
    // Characteristics
    public String StudentID;
    public String StudentName;
    public String StudentAddress;
    public long StudentPhn;
    public char Grade;

    public Student(String a, String b, String c, long d, char e)
    {
        this.StudentID = a;
        this.StudentName = b;
        this.StudentAddress = c;
        this.StudentPhn = d;
        this.Grade = e;
    }

    // Getter methods
    public String getStudentID()
    {
        return this.StudentID;
    }

    public String getStudentName()
    {
        return this.StudentName;
    }

    public String getStudentAddress()
    {
        return this.StudentAddress;
    }

    public long getStudentPhn()
    {
        return this.StudentPhn;
    }

    public char getGrade()
    {
        return this.Grade;
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////////////////

class StudentData
{
    Scanner sobj = new Scanner(System.in);

    // To store the data into ArrayList
    ArrayList<Student> Database = new ArrayList<>();

    // Adding record to arraylist
    public void AddRecord()
    {
        String file = "StudentRecord.csv";
        System.out.println("-------------Enter Details------------");

        System.out.println("Enter Student ID :");
        String ID = sobj.nextLine();

        // Checking if id is already present in arraylist
        for(Student s : Database)
        {   
            if(s.getStudentID().equals(ID))
            {
                System.out.println("Error : Student ID should be unique. Please enter again.");
                sobj.nextLine();
                return;
            }
        }

        // Checking if id is already present in file
        try(BufferedReader br = new BufferedReader(new FileReader(file)))
        { 
            String line = "";

            while((line = br.readLine()) != null)
            {
                String[] data = line.split(",");

                String id = data[0].trim();

                if(id.equals(ID))
                {
                    System.out.println("Error : Student ID should be unique. Please enter again.");
                    sobj.nextLine();
                    return;
                }
            }
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("Enter Student Name : ");
        String Name = sobj.nextLine();

        System.out.println("Enter Student Address : ");
        String Address = sobj.nextLine();

        System.out.println("Enter Student Phone Number : ");
        long Mobile = sobj.nextLong();

        // Converting long to string
        String No = Long.toString(Mobile);

        // Checking if there are 10 digits in mobile no
        if(!(No.matches("^\\d{10}$")))
        {
            System.out.println("Error : Number should be of 10 digits.");
            return;
        }

        System.out.println("Enter Student Grade : e.g.(A,B,C,D,E,F)");
        char grade = sobj.next().charAt(0);

        sobj.nextLine();  // For stopping cursor

        // Checking if grade upper case and it is in between rabnge
        if(!(Character.isUpperCase(grade)) || grade < 'A' || grade > 'F')
        {
            System.out.println("Error : Invalid grade.");
            return;
        }

        Student obj = new Student(ID, Name, Address, Mobile, grade);

        // Adding data to arraylist
        Database.add(obj);

        System.out.println("Records added successfully..."); 
        
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////

    // Displaying records from file
    public void DisplayRecord()
    {
        String file = "StudentRecord.csv";
        System.out.println("--------------Displaying Records---------------------");

        String data = "";

        try(BufferedReader br = new BufferedReader(new FileReader(file)))
        {
            while((data = br.readLine()) != null)
            {
                System.out.println(data);
            }
        }
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }

        System.out.println("----------------------------------------------------");
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////

    // Exporting data into csv file
    public void ExportTocsv()
    {
        File fobj = new File("StudentRecord.csv");
        
        // For writing data into csv file 
        try(FileWriter fr = new FileWriter(fobj,true)) // append mode for adding record without overwriting previous
        {
            // if file not exists
            if(!fobj.exists())
            {  
                fobj.createNewFile();
            }

            // if file is empty
            if(fobj.length() == 0)
            { 
                fr.write("ID,Name,Address,MobileNo,Grade\n");
            }

            for(Student e : Database)
            {
                // Getting phone number and converting it to string
                long Phone = e.getStudentPhn();
                String num = Long.toString(Phone);

                // Writing data
                fr.write(e.getStudentID()+","
                            +e.getStudentName().replace(","," ")+","
                            +e.getStudentAddress()+","
                            +num.replace(","," ")+","
                            +e.getGrade()+"\n");
            }

            System.out.println("Records exported successfully");

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////

    public void UpdateRecord()
    {
        System.out.println("Enter student ID for which you want to update record :");
        String ID = sobj.next().trim();

        File file = new File("StudentRecord.csv");
        File temp = new File("TempRecord.csv");

        String line;
        boolean b = false;

        // For Reading data from file
        try(BufferedReader br = new BufferedReader(new FileReader(file)))
        { 
            // For writing data to file
            try(BufferedWriter bobj = new BufferedWriter(new FileWriter(temp)))
            {  
                while((line = br.readLine()) != null)
                {
                    String[] data = line.split(",");

                    String id = data[0].trim();

                    // if id is equal
                    if(id.trim().equals(ID.trim()))
                    {
                        b = true;

                        sobj.nextLine(); 

                        // Write updated data
                        System.out.println("Enter Name which you want to update :");
                        String name = sobj.nextLine();

                        System.out.println("Enter address you want to update :");
                        String Address = sobj.nextLine();

                        System.out.println("Enter Phone number you want to change : ");
                        long mobile = Long.parseLong(sobj.nextLine());

                        String No = Long.toString(mobile);

                        if(!(No.matches("^\\d{10}$")))
                        {
                            System.out.println("Error : Number should be of 10 digits.");
                            temp.delete();
                            return;
                        }

                        System.out.println("Enter grade you want to change : ");
                        char grade = sobj.next().charAt(0);

                        if(!(Character.isUpperCase(grade)) || grade < 'A' || grade > 'F')
                        {
                            System.out.println("Error : Invalid grade.");
                            temp.delete();
                            return;
                        }
                          
                        String updatedRecord = id + "," + name + "," + Address + "," + mobile + "," +grade;

                        // Writing updated record to temp file
                        bobj.write(updatedRecord);
                        bobj.newLine();
                       
                    }
                    else
                    {  
                        bobj.write(line);
                        bobj.newLine();
                    }
                }
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
            }
            
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        System.gc();
        
        if(b)
        {
            // Deleting original file
           b = file.delete();

            if(b)
            {  
                // Renaming temp file with original file name
                b = temp.renameTo(file);

                if(b)
                {
                    System.out.println("Record updated successfully of Student ID "+ID);
                    sobj.nextLine();
                }
                else
                {
                    System.out.println("Record not updated for Student ID "+ID);
                }
            }
            else
            {
                System.out.println("File not gets deleted");
            }
        }
        else
        {
            // If id is not find delete temp file
            temp.delete();
            System.out.println("No matching record found with Student ID "+ID);
            sobj.nextLine();
        }
    }

    /////////////////////////////////////////////////////////////////////////////////////////////////////
    
    public void DeleteRecord() 
    { 
        System.out.println("Enter student ID for which you want to delete record :");
        String ID = sobj.next().trim();

        File file = new File("StudentRecord.csv");
        File temp = new File("TempRecord.csv");
        boolean b = false;
        String line = "";

        // Deleting record from arraylist with iterator
        Iterator<Student> iobj = Database.iterator();
        
        while(iobj.hasNext())
        {   
            Student stobj = iobj.next();

            if(stobj.getStudentID().equals(ID))
            {
                iobj.remove();
            }
        }

        // For Reading data from file
        try(BufferedReader br = new BufferedReader(new FileReader(file)))
        { 
            // For writing data to file
            try(BufferedWriter bobj = new BufferedWriter(new FileWriter(temp)))
            {  
                while((line = br.readLine()) != null)
                {
                    String[] data = line.split(",");

                    String id = data[0].trim();

                    // if id is equal
                    if(id.equals(ID))
                    {
                        b = true;
                        continue;
                    }

                    // Writing records to temp file
                    bobj.write(line);
                    bobj.newLine();
                }
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
            }
            
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        // For calling garbage collector
        System.gc();
        
        if(b)
        {
            // Deleting original file
           b = file.delete();

            if(b)
            {  
                // Renaming temp file with original file name
                b = temp.renameTo(file);

                if(b)
                {
                    System.out.println("Record deleted successfully of Student ID "+ID);
                    sobj.nextLine();
                }
                else
                {
                    System.out.println("Record not deleted for Student ID "+ID);
                }
            }
            else
            {
                System.out.println("File not gets deleted");
            }
        }
        else
        {
            // If id is not find delete temp file
            temp.delete();
            System.out.println("No matching record found with Student ID "+ID);
            sobj.nextLine();
        }
    }


}

///////////////////////////////////////////////////////////////////////////////////////////////////////////

public class Task2 
{
    public static void main(String[] args) 
    {
        
        Scanner sobj = new Scanner(System.in);

        StudentData obj =  new StudentData();

        System.out.println("-----------------------------------------------------------------");
        System.out.println("---------------------Student Record System-----------------------");
        System.out.println("-----------------------------------------------------------------");

        int iChoice = 0;

        do
        {
            // Choices
            System.out.println("Please select appropriate option");
            System.out.println("1 : Add new record");
            System.out.println("2 : View records");
            System.out.println("3 : Export records to csv file");
            System.out.println("4 : Update record");
            System.out.println("5 : Delete record");
            System.out.println("6 : Exit the application");

            iChoice = sobj.nextInt();

            // Menu driven
            switch(iChoice)
            {
                
                case 1 : obj.AddRecord();
                         break;
                
                case 2 : obj.DisplayRecord();
                         break;

                case 3 : obj.ExportTocsv();
                         break;

                case 4 : obj.UpdateRecord();
                         break;

                case 5 : obj.DeleteRecord();
                         break;

                case 6 : System.out.println("------------------------------------------------------------");
                         System.out.println("-------------------Thank you for using----------------------");
                         System.out.println("------------------------------------------------------------");
                         break;

                default : System.out.println("Please enter valid option");
                          break;
            }

        }
        while(iChoice != 6);
        
    }
}
