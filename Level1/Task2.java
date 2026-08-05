// Task 2: Create a temperature converter (Celsius ↔️ Fahrenheit)

package Level1;
import java.util.Scanner;

class Logic
{
    // Converting cel to far
    public float CelToFar(float cel)
    {
        float Far = 0.0f;

        Far = (float)((cel * 1.8) + 32);

        return Far;

    }
}

class Task2 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        float temp = 0.0f;
        float Result = 0.0f;

        // Accepting temp ti celsius
        System.out.println("Enter temperature in celsius : ");
        temp = sobj.nextFloat();

        Logic lobj = new Logic();
        Result = lobj.CelToFar(temp);

        System.out.println("Temperature in Fahrenheit is : "+Result+" F");

    }
}
