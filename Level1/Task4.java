// Task 4: Generate a secure random password based on user preferences

package Level1;
import java.util.Scanner;

class Logic
{
    // Checking different test cases
    public boolean CheckPass(String pass)
    {
        int i = 0;
        boolean b = false;
        int Lower = 0;
        int Upper = 0;
        int Symbol = 0;
        int Digit = 0;

        for(i = 0; i < pass.length(); i++)
        {
            if(Character.isLowerCase(pass.charAt(i)))
            {   
                Lower++;
            }

            if(Character.isUpperCase(pass.charAt(i)))
            {   
                Upper++;
            }

            if(!Character.isLetterOrDigit(pass.charAt(i)))
            {
                Symbol++;
            }
            if(Character.isDigit(pass.charAt(i)))
            {
                Digit++;
            }
        }

        // If any of the test case failed its corresponding action will be performed
        if(Lower == 0 || Upper == 0 || Symbol == 0 || Digit == 0)
        {
            if(Lower == 0)
            {
                System.out.println("Your password doesn't contain any lowercase letter");
                System.out.println("Try again with new password");
                System.out.println("-----------------------------------------------------------------------------------------------");
            }
            else if(Upper == 0)
            {
                System.out.println("Your password doesn't contain any uppercase letter");
                System.out.println("Try again with new password");
                System.out.println("-----------------------------------------------------------------------------------------------");
            }
            else if(Symbol == 0)
            {
                System.out.println("Your password doesn't contain any speacial symbol");
                System.out.println("Try again with new password");
                System.out.println("-----------------------------------------------------------------------------------------------");
            }
            else if(Digit == 0)
            {
                System.out.println("Your password doesn't contain any digit");
                System.out.println("Try again with new password");
                System.out.println("-----------------------------------------------------------------------------------------------");
            }
        }

        // Password created successfully with all test cases
        else
        {
            b = true;
        }

        return b;
    }
}

class Task4
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int i = 0;
        String password = "";
        boolean b = false;

        System.out.println("Enter a password which consists maximum 12 character including a uppercase, a lowercase,"+"\n"+"a special symbol and a digit in it");

        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.println("-----------------------------------------------------------------------------------------------");
        while(true) 
        {   
            password = sobj.nextLine();

            // If password length is more than 12
            if(password.length() > 12)
            {
                System.out.println("Error : Your password is too long...");
                System.out.println("Try again with new password");
                System.out.println("-----------------------------------------------------------------------------------------------");
            }
            else
            {
                Logic lobj = new Logic();
                b = lobj.CheckPass(password);  // return value stored in b

                if(b == true)
                {
                    System.out.println("Congratulations!!! Password is being successfully created...");
                    System.out.println("Your password is :"+password);
                    break;
                }
            }
                    
        }
        
    }
}
