package Review.Sections;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Files {
    public static void main(String[] args) throws FileNotFoundException {
        File file1=new File("test.txt");
        Scanner sc=new Scanner(file1);
        ArrayList<String> studentList=new ArrayList<>();
        while(sc.hasNextLine()){
            studentList.add(sc.nextLine());
        }
        while(true){
            System.out.println("Type in 'S' to grab a lucky dog");
            Scanner sc1=new Scanner(System.in);
            String input =sc1.nextLine();
            if(input.equals("S")|| input.equals("s")){
                System.out.println(studentList.get((int)(Math.random()*studentList.size())));
            }
            else{
                System.out.println("Stopped by user");
                break;
            }
        }
    }

}
