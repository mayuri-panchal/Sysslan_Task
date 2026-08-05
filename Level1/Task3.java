// Task 3: Calculate student grade averages using arrays

package Level1;
import java.util.Scanner;

class Logic
{
    // Calculating average
    public float Average(float Arr[], int total)
    {
        float Sum = 0;
        int i = 0;
        float avg = 0.0f;

        for(i = 0; i < total; i++)
        {
            Sum = Sum + Arr[i];
        }

        avg = Sum / total;

        return avg;

    }
}

class Task3 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        int size = 0;
        int i = 0;
        float Result = 0.0f;

        System.out.println("Enter total number of students :");
        size = sobj.nextInt();

        float Arr[] = new float[size];
        
        // Accepting students marks
        System.out.println("Enter students grade/marks :");
        for(i = 0; i < size; i++)
        {
            Arr[i] = sobj.nextFloat();
        }

        Logic lobj = new Logic();
        Result = lobj.Average(Arr,size);

        System.out.println("Average of student's grade :"+Result);

    }
}
