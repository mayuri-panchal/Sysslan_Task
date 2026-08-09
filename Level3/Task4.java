// Task 4 : Timestamped log file generator

package Level3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Logic
{
    public void WriteLog(File filename, String message) 
    {
        // Writing to a file append mode
        try(BufferedWriter bobj = new BufferedWriter(new FileWriter(filename,true)))
        {   
            // Getting current date and time
            LocalDateTime timestamp = LocalDateTime.now();

            // Format of display timestamp with message
            String log = "[" + timestamp + "]" + message;

            // Writing to a log file
            bobj.write(log);
            bobj.newLine();  // For next log

            // To push message directly to HD through stream safely
            bobj.flush();

            System.out.println("Data written successfully...");

            bobj.close();
        }
        catch(Exception e)
        {
            System.out.println("There is error in logging message"+e.getMessage());
        }
    }
}

public class Task4
{
    public static void main(String[] args) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        LocalDateTime lobj = LocalDateTime.now();

        // Formatting date and time in pattern
        DateTimeFormatter dobj = DateTimeFormatter.ofPattern("yyyy-MM-dd_hh-mm-ss");

        // Converting same format of date and time to filename
        String Filename = lobj.format(dobj) + ".log";

        System.out.println(Filename);

        File fobj = new File(Filename);

        if(!(fobj.exists()))
        {
            // Creating file
            fobj.createNewFile();
            System.out.println("File created successfully...");
            System.out.println("*****************************************");
        }
       
        System.out.println("Enter message you want write : ");
        String message = sobj.nextLine();

        System.out.println("*****************************************");

        Logic obj = new Logic();
        obj.WriteLog(fobj, message);
                    
        sobj.close();

    }
    
}
