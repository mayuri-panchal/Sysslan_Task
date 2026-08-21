// Task 1: Develop a two-player console Tic-Tac-Toe game

package Level2;
import java.util.Scanner;

class Logic
{
    int i = 0, j = 0;
    boolean b = false;

    // Displaying Array
    public void Display(char Arr[][])
    {
        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                System.out.print(Arr[i][j]);
            }
            System.out.println();
        }      
    }

    // Checking win or not
    public boolean Win(char Arr[][])
    {
        for(i = 0; i < 3; i++)
        {
            if(Arr[i][0] != '-' && Arr[i][0] == Arr[i][1] && Arr[i][1] == Arr[i][2])  // Row
            {
                b = true;
            }
            if(Arr[0][i] != '-' && Arr[0][i] == Arr[1][i] && Arr[1][i] == Arr[2][i])   // Column
            {
                b = true;
            }
            if(Arr[0][0] != '-' && Arr[0][0] == Arr[1][1] && Arr[1][1] == Arr[2][2])  // diagonal
            {
                b = true;
            }
            if(Arr[0][2] != '-' && Arr[0][2] == Arr[1][1] && Arr[1][1] == Arr[2][0])  // diagonal
            {
                b = true;
            }
        }

        return b;
    }

    // Checking game draw or not
    public boolean Draw(char Arr[][],int counter)
    {
        for(i = 0; i < 3; i++)
        {
            for(j = 0; j < 3; j++)
            {
                if(Arr[i][j] != '-' && counter == 9)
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

        char Arr[][] = {{'-','-','-'},
                        {'-','-','-'},
                        {'-','-','-'}};
        int pos1 = 0;
        int pos2 = 0;
        boolean b = false;
        char currentPlayer = 'X';
        int counter = 0;
        int position = 0;

        Logic lobj = new Logic();

        System.out.println("Let's start playing...");

        lobj.Display(Arr);

        while(true)
        {
            System.out.println("Enter position for Player "+currentPlayer+ " between (1-9)");

            System.out.println("------------------------------------------------------------");

            position = sobj.nextInt();

            // Converting position into row and column
            pos1 = (position - 1) / 3;
            pos2 = (position - 1) % 3;

            // Checking positions are valid or not for 3*3 matrix i.e 0,1,2
            if(pos1 < 0 || pos1 > 2 || pos2 < 0 || pos2 > 2)
            {
                System.out.println("Invalid position please try again");
                continue;
            }

            if(Arr[pos1][pos2] != '-')
            {
                System.out.println("Already marked entry please try again");
                continue;
            }

            Arr[pos1][pos2] = currentPlayer;
            counter++;

            b = lobj.Win(Arr);
            if(b == true)
            {
                System.out.println("Congratulations!!! You won");
                lobj.Display(Arr);
                break;
            }

            b = lobj.Draw(Arr,counter);
            if(b == true)
            {
                System.out.println("Oopsss!!! Match draw");
                lobj.Display(Arr);
                break;
            }

            lobj.Display(Arr);

            // Switching between players
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';

        }

    }
    
}
