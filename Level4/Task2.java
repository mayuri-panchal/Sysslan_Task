// Task2 : Daily task manager with load/save functionality

package Level4;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Task
{
    public String TaskName;
    public String Description;
    public char Status;

    public Task(String a, String b, char c)
    {
        this.TaskName = a;
        this.Description = b;
        this.Status = c;
    }

    public String getTaskName()
    {
        return this.TaskName;
    }

    public String getDescription()
    {
        return this.Description;
    }

    public char getStatus()
    {
        return this.Status;
    }

    public String toString()
    {
        return "Task Name : "+TaskName+" | "+"Description : "+Description+" | "+"Status : "+Status;
    }

}

class Manager
{
    ArrayList<Task> data = new ArrayList<>();
    Scanner sobj = new Scanner(System.in);

    public void AddTask()
    {
        System.out.println("Enter Task name:");
        String tname = sobj.nextLine();

        System.out.println("Enter Task description:");
        String tdes = sobj.nextLine();

        System.out.println("Enter status as Completed/Incompleted/Ongoing process:(C/I/O)");
        char stat = sobj.nextLine().charAt(0);

        if(stat == 'c' || stat == 'C' || stat == 'i' || stat == 'I' ||stat == 'o' ||stat == 'O')
        {
            Task tobj = new Task(tname, tdes, stat);
            data.add(tobj);
        }
        else
        {
            System.out.println("Enter valid status");
            return;
        }

        System.out.println("Tasks added successfully");
    }

    ///////////////////////////////////////////////////////////////////////////////////////////

    public void ViewTask()
    {
        System.out.println("--------------Displaying Tasks---------------------");

        for(Task t : data)
        {
            System.out.println(t);
        }

        System.out.println("----------------------------------------------------");
    }

    ///////////////////////////////////////////////////////////////////////////////////////////

    public void SaveTask()
    {
        File fobj = new File("DailyTask.txt");
        
        // For writing data into txt file 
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
                fr.write("Task Name | Description | Status\n");
            }

            for(Task t : data)
            {
                // Writing data
                fr.write(t.getTaskName()+" | "
                            +t.getDescription()+" | "
                            +t.getStatus()+"\n");
            }

            System.out.println("Task saved successfully");

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////////

    public void LoadTask()
    {
        File fobj = new File("DailyTask.txt");
        String line = "";

        System.out.println("-----Loading Tasks from the file----");

        // if file exists
        if(fobj.exists())
        {   
            // For Reading data from file
            try(BufferedReader br = new BufferedReader(new FileReader(fobj)))
            { 
                while((line = br.readLine()) != null)
                {
                    System.out.println(line);
                }
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
            }
        }
        else
        {
            System.out.println("There is no file exists");
        }

        System.out.println("------------------------------------");
    }

}

public class Task2 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        Manager mobj = new Manager();

        int choice = 0;

            do
            {
                System.out.println("*******Enter Choice*******");
                System.out.println("1 : Add Task");
                System.out.println("2 : View Task");
                System.out.println("3 : Save Task");
                System.out.println("4 : Load Task");
                System.out.println("5 : Exit");

                choice = sobj.nextInt();

                switch(choice)
                {  
                    case 1 : mobj.AddTask();
                        break;

                    case 2 : mobj.ViewTask();
                            break;

                    case 3 : mobj.SaveTask();
                            break;

                    case 4 : mobj.LoadTask();
                            break;

                    case 5 : System.out.println("Thank you for using our application");
                            break;

                    default : System.out.println("Enter valid choice");

                }
            
            }while(choice != 5);
    }
    
}
