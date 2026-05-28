package Review.Sections;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FilePractice {
    public static void main(String[] args) throws FileNotFoundException {
        File file=new File("test.txt");
        Scanner scanner=new Scanner(file);
        while(scanner.hasNextLine()){
            String line=scanner.nextLine();
            String[] name=line.split(" ");
            System.out.println(name[1]);
         }
    }
}
