package Review.Practice;
import java.util.Scanner;
import java.util.ArrayList;

public class ArraylistSearch {
    public static void main(String[] args) {
//        用array list的remove的时候要记着减一个数
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        while (true) {
            String name = sc.next();
            if (name.equals("stop"))
                break;
            names.add(name);
        }
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();
        for (int i=0;i<names.size()-1;i++) {
            if(names.get(i).equals("phy")){
                names.remove(i);
                i--;
            }
        }
        for (String name : names) {
            System.out.print(name + " ");
        }
    }

}
