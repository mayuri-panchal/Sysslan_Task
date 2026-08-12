// Task 1 : Automated file organizer by file type

package Level4;

import java.util.Scanner;
import java.util.Set;
import java.util.stream.Stream;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Collectors;

class Logic
{
    // For checking files name in folder and returns total no of files present
    public int CheckNameFile(Path p)
    {
        int count = 0;

        // Used to go through contents of folder
        try(DirectoryStream<Path> dobj = Files.newDirectoryStream(p))
        {
            System.out.println("-----Name of files from folder-----");

            // To check every item inside strem
            for(Path pobj : dobj)
            {
                // Checking if file is regular
                if(Files.isRegularFile(pobj))
                {
                    System.out.println(pobj.getFileName());
                    count++;
                }
            }
            System.out.println("-----------------------------------");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        return count;
    }

    // To get the extensions of file
    public static String CheckExtension(Path p)
    {
        // Getting file name
        String file = p.getFileName().toString();

        // Getting index of .
        int dot = file.lastIndexOf('.');

        // Checking if . is not at first place 
        if(dot > 0)
        {
            return file.substring(dot + 1).toLowerCase();  // returning substring of string file name
        }

        return "";  // if no extension found
    }

    // To move the file 
    public static void FileMoved(Path p, Path t)
    {
        // combines target folder with file name
        Path target = t.resolve(p.getFileName());

        try
        {
            // if target folder is not present
            if(Files.notExists(t))
            {
                Files.createDirectories(t);
            }

            // moving files from source to destination and it prevents error by overwriting existing file with same name
            Files.move(p,target,StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Moved Successfully : "+p.getFileName());
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}

public class Task1 
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        int ret = 0;

        Path pobj = Paths.get("C:\\Users\\mayuri\\OneDrive\\Desktop\\FilesType"); // Folder already present with multiple files extension
        Path pobj1 = Paths.get("C:\\Users\\mayuri\\OneDrive\\Desktop\\DocumentFolder"); 
        Path pobj2 = Paths.get("C:\\Users\\mayuri\\OneDrive\\Desktop\\ImageFolder");
        Path pobj3 = Paths.get("C:\\Users\\mayuri\\OneDrive\\Desktop\\ProgrammingFolder");

        Logic lobj = new Logic();
        ret = lobj.CheckNameFile(pobj);
        
        System.out.println("Total no of files : "+ret);

        System.out.println("---------------------------------------");

        // To read files inside folder
        try(Stream<Path> dobj = Files.list(pobj))
        {
            // To hold unique text values and starts stream using dobj
            Set<String> exten = dobj

            // Ensure only regular files pass through stream pipeline
            .filter(Files::isRegularFile)
            // To extract extension
            .map(Logic:: CheckExtension)
            // filters out files which don't have extension
            .filter(ext -> !ext.isEmpty())
            // gathers all extensions and stores in Set
            .collect(Collectors.toSet());
            
            System.out.println("Extensions of files are : ");
            System.out.println(exten);
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("-------------------------------------");

        // Getting extension from user to move that file into another folder
        System.out.println("Enter extension from above set which you want to combined in folder : ");
        String extension = sobj.nextLine();

        switch(extension)
        {                            // opens stream to list all files inside folder path
            case "txt" ,"pdf":  try(Stream<Path> dobj1 = Files.list(pobj))
                                {
                                    // Starts execution of strem
                                    dobj1
                                        // Evaluate every path in stream
                                        .filter(path -> Logic.CheckExtension(path).equalsIgnoreCase(extension))
                                        // takes every file which passed filter
                                        .forEach(file -> Logic.FileMoved(file, pobj1));

                                    System.out.println("All "+extension+" combined");
                                }
                                catch(Exception e)
                                {
                                    System.out.println(e.getMessage());
                                }
                                break;

            case "png" ,"jpg":  try(Stream<Path> dobj1 = Files.list(pobj))
                                {
                                    dobj1
                                        .filter(path -> Logic.CheckExtension(path).equalsIgnoreCase(extension))
                                        .forEach(file -> Logic.FileMoved(file, pobj2));

                                    System.out.println("All "+extension+" combined");
                                }
                                catch(Exception e)
                                {
                                    System.out.println(e.getMessage());
                                }
                                break;

            case "c" ,"java":   try(Stream<Path> dobj1 = Files.list(pobj))
                                {
                                    dobj1
                                        .filter(path -> Logic.CheckExtension(path).equalsIgnoreCase(extension))
                                        .forEach(file -> Logic.FileMoved(file, pobj3));

                                    System.out.println("All "+extension+" combined");
                                }
                                catch(Exception e)
                                {
                                    System.out.println(e.getMessage());
                                }
                                break;

            default :           System.out.println("Enter valid extension. There is no such extension found");

        }
        
    }
}
