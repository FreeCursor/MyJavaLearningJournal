package Review.Sections.ArrayList;
import java.util.ArrayList;

public class ArrayList_1 {
    public static void main(String []args){
        ArrayList<String>names=new ArrayList<>();
        names.add("pu");
        names.add("yang");
        System.out.println(names);
        names.remove("pu");
        System.out.println(names);
        names.add(0,"pu");
        System.out.println(names);
        System.out.println(names.get(1));
    }
}
