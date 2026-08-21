// Task3 : Student report generator with formatted output

package Level4;

import java.util.ArrayList;
import java.util.Scanner;

class Entry
{
    public String StudName;
    public int StudRollNo;
    public float[] Marks;
    
    public Entry(String a, int b, float[] c)
    {
        this.StudName = a;
        this.StudRollNo = b;
        this.Marks = c;
    }

    public String getName()
    {
        return this.StudName;
    }

    public int getRollNo()
    {
        return this.StudRollNo;
    }

    public float[] getMarks()
    {
        return this.Marks;
    }
}

class Student
{
    ArrayList<Entry> data = new ArrayList<>();
    Scanner sobj = new Scanner(System.in);

    public float[] AddRecord()
    {
        System.out.println("Enter Name of Student :");
        String Name = sobj.nextLine();

        System.out.println("Enter Roll No :");
        int RollNo = sobj.nextInt();

        String[] Subject = {"Marathi","English","Social Science","History","Geography","Science"};

        System.out.println("Enter Marks of following subjects out of 100:");

        float[] Marks = new float[Subject.length];

        for(int i = 0; i < Marks.length; i++)
        {
            System.out.println("Enter marks of "+Subject[i]+" :");
            Marks[i] = sobj.nextFloat();
            
            if(Marks[i] > 100)
            {
                System.out.println("Enter valid marks");
                i--;
            }
        }

        Entry eobj = new Entry(Name, RollNo, Marks);
        data.add(eobj);

        return Marks;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////

    public float CalculateTotal(float[] Marks)
    {
        float Sum = 0.0f;

        for(int i = 0; i < Marks.length; i++)
        {
            Sum = Sum + Marks[i];
        }

        return Sum;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////

    public float CalculateAverage(float sum, float[] marks)
    {
        float Average = 0.0f;

        Average = sum / marks.length;

        return Average;
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////

    public void DisplayReport(float[] Marks)
    {
        System.out.println("------STUDENT REPORT CARD-----");

        String name = null;
        int Rollno = 0;

        for(Entry e : data)
        {
            name = e.getName();
            Rollno = e.getRollNo();
        }

        System.out.println("Student Name : "+name);
        System.out.println("Roll No : "+Rollno);

        System.out.println("------------------------------");
        System.out.println("------------------------------");

        System.out.println("Mark of Marathi : "+Marks[0]);
        System.out.println("Mark of English : "+Marks[1]);
        System.out.println("Mark of Social Science : "+Marks[2]);
        System.out.println("Mark of History : "+Marks[3]);
        System.out.println("Mark of Geography : "+Marks[4]);
        System.out.println("Mark of Science : "+Marks[5]);

        System.out.println("------------------------------");

        float sum = CalculateTotal(Marks);
        float avg = CalculateAverage(sum,Marks);

        System.out.println("Total Marks : "+sum);
        System.out.println("Average of marks : "+avg);

        char grade = '\0';

        if(avg >= 80.0)
        {
            grade = 'A';
        }
        else if(avg >= 60.0)
        {
            grade = 'B';
        }
        else if(avg >= 40.0)
        {
            grade = 'C';
        }
        else if(avg >= 30.0)
        {
            grade = 'D';
        }
        else
        {
            grade = 'F';
        }

        System.out.println("Student's Grade : "+grade);

        System.out.println("------------------------------");
    }
}

public class Task3 
{
    public static void main(String[] args) 
    {
        Student sobj = new Student();

        float[] marks = sobj.AddRecord();

        float Total = sobj.CalculateTotal(marks);

        sobj.CalculateAverage(Total,marks);

        sobj.DisplayReport(marks);

    }
    
}
