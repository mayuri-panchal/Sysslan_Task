// Task4 : CSV data processor by summaries and analytics

package Level4;

import java.io.*;
import java.util.*;

class Record
{
    public String StudName;
    public int RollNo;
    public int Marks;

    public Record(String a, int b, int c)
    {
        this.StudName = a;
        this.RollNo = b;
        this.Marks = c;
    }
}

class Logic
{
    Scanner sobj = new Scanner(System.in);

    File fobj = new File("Record.csv");

    Map<String,Record> mobj = new HashMap<>();

    public void ReadFile()
    {
        String data = "";

        try(BufferedReader br = new BufferedReader(new FileReader(fobj)))
        {
            String header = br.readLine();

            while((data = br.readLine()) != null)
            {
                String[] col = data.split(",");

                String name = col[0].trim();
                int rollno = Integer.parseInt(col[1].trim());
                int marks = Integer.parseInt(col[2].trim());

                Record robj = new Record(name,rollno,marks);
                mobj.put(name,robj);
            }

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("-----------------------Total Data from file--------------------------------");

        mobj.forEach((name,robj) ->
        System.out.println("Name : " +name+" | "+"Roll No : "+robj.RollNo +" | "+"Marks : "+robj.Marks));

        System.out.println("---------------------------------------------------------------------------");
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void SummaryByRoll()
    {
        System.out.println("Enter roll no of which you want to see marks:");
        int rno = sobj.nextInt();

        boolean b = false;

        if(mobj.isEmpty())
        {
            System.out.println("Nothing to display as database is empty");
            System.out.println("------------------------------------------------------------");

            return;
        }

        for(Map.Entry<String,Record> e : mobj.entrySet())
        {
            Record r = e.getValue();

            if(r.RollNo == rno)
            {
                System.out.println("Summary by roll no");
                System.out.println("------------------------------------------------------------");
                System.out.println("Name : " +r.StudName+" | "+"Marks : "+r.Marks);
                b = true;
                break;
            }

        }

        if(b != true)
        {
            System.out.println("There is no such roll no present");
        }

        
        System.out.println("------------------------------------------------------------");
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void SummaryByTotal()
    {
        int Total = 0;

        System.out.println("--------------------------------------------------------------------------");

        mobj.forEach((name,robj) ->
        System.out.println("Name : " +name+" | "+"Roll No : "+robj.RollNo +" | "+"Marks : "+robj.Marks));

        System.out.println("----------------------------Summary By Total-------------------------------");

        for(Record r : mobj.values())
        {
            Total = Total + r.Marks;
        }

        System.out.println("Total of Marks : "+Total);

    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void SummaryByAverage()
    {
        int Total = 0;
        int Average = 0;

        int TotalRows = mobj.size();

        System.out.println("---------------------------------------------------------------------------");

        mobj.forEach((name,robj) ->
        System.out.println("Name : " +name+" | "+"Roll No : "+robj.RollNo +" | "+"Marks : "+robj.Marks));

        System.out.println("----------------------Summary By Average-----------------------------------");

        for(Record r : mobj.values())
        {
            Total = Total + r.Marks;
        }

        Average = Total / TotalRows;

        System.out.println("Average of Marks : "+Average);

    }
    

}

public class Task4 
{
    public static void main(String[] args) 
    {
        
        Scanner sobj = new Scanner(System.in);

        Logic lobj = new Logic();

        int iChoice = 0;

        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Read data from file");
            System.out.println("2 : Summary of data by roll no");
            System.out.println("3 : Summary of data by Total");
            System.out.println("4 : Summary of data by Average");
            System.out.println("5 : Exit the application");

            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                case 1 : lobj.ReadFile();
                         break;

                case 2 : lobj.SummaryByRoll();
                         break;

                case 3 : lobj.SummaryByTotal();
                         break;

                case 4 : lobj.SummaryByAverage();
                         break;

                case 5 : System.out.println("------------------------------------------------------------");
                         System.out.println("---------------------Thank you for using--------------------");
                         System.out.println("------------------------------------------------------------");
                         break;

                default : System.out.println("Please enter valid option");
                          break;
            }

        }
        while(iChoice != 5);
        
    }
    
}
