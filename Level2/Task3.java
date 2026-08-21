// Task 3: Encrypt and decrypt text files using basic algorithms

package Level2;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

class Task3
{
    public static void main(String A[]) throws Exception
    {
        int i = 0;
        byte Key = 0x11;
    
        File fobj = new File("data.txt");

        // To read input
        FileInputStream fiobj = new FileInputStream(fobj);

        // For storing input from file
        byte Buffer[] = new byte[200];

        // Input read from file and stored in Buffer
        fiobj.read(Buffer,0,200);

        // To convert byte array to string
        String result = new String(Buffer,StandardCharsets.UTF_8);

        System.out.println("Data before encryption :");
        System.out.println(result);

        System.out.println("*****************************************************");
    
        File fobj1 = new File("Encrypt.txt");
        fobj1.createNewFile();

        // For writing input into file
        FileOutputStream foobj = new FileOutputStream(fobj1);

        // Encryption logic with key
        for(i = 0; i < 200; i++)
        {
            Buffer[i] = (byte)(Buffer[i] ^ Key);
        }

        result = new String(Buffer,StandardCharsets.UTF_8);
        
        // To write input from Buffer to file
        foobj.write(Buffer,0,200);

        System.out.println("Data after encryption :" +"\n"+result);
        System.out.println("Data encrypted successfully");

        System.out.println("*****************************************************");

        File fobj2 = new File("Decrypt.txt");
        fobj2.createNewFile();

        FileInputStream fiobj1 = new FileInputStream(fobj1);

        // To get all encrypted bytes 
        byte[] encrybyte = Files.readAllBytes(Path.of("Encrypt.txt"));

        // Reading encrypted bytes
        fiobj1.read(encrybyte,0,200);

        FileOutputStream foobj1 = new FileOutputStream(fobj2);
        
        // Decryption logic
        for(i = 0; i < 200; i++)
        {
            encrybyte[i] = (byte)(encrybyte[i] ^ Key);
        }

        // Write into extracted file
        foobj1.write(encrybyte,0,200);

        result = new String(encrybyte,StandardCharsets.UTF_8);

        System.out.println("Data after decryption :"+"\n"+result);
        System.out.println("Data decrypted successfully");

    }
    
}

