// Task 1: Display a 3×3 number grid using arrays and check if a number exists

package Level1;
import java.util.Scanner;

class Logic
{
    // Searching logic
    public boolean Search(int Arr[][], int n)
    {
        int i = 0,j = 0;
        boolean b = false;
    
        for(i = 0;i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                if(Arr[i][j] == n)
                {
                    b = true;
                }
            }
        }
        return b;
    }
}

class Task1 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        int i = 0,j = 0;
        boolean Result = false;

        int Arr[][] = new int[3][3];

        // Accepting elements of array
        System.out.println("Enter elements of 3*3 grid : ");
        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                Arr[i][j] = sobj.nextInt();
            }
        }

        // Displaying elements of array
        System.out.println("Displaying 3*3 grid array....");
        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                System.out.print(Arr[i][j] + "\t");
            }
            System.out.println();
        }

        // Accepting Searching element
        System.out.println("Enter element to be searched:");
        int search = sobj.nextInt();

        Logic lobj = new Logic();
        Result = lobj.Search(Arr,search);

        if(Result == true)
        {
            System.out.println("Element is found in grid");
        }
        else
        {
            System.out.println("Element is not found in grid");
        }

    }
    
}
