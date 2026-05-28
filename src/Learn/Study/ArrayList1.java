package Learn.Study;
import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        // 1st 用法
        ArrayList<String> list1=new ArrayList<>();
        list1.add("zs");
        list1.add("ls");
        list1.add("we");
        System.out.println(list1);
        // 2 用法在指定位置添加
        list1.add(1,"xm");
        System.out.println(list1);
        // 3.删除
        //  会有返回值，返回删除的元素
        System.out.println(list1.remove(1));
        System.out.println(list1);
        // 输入元素来删除，同样会返回
        list1.remove("we");
        System.out.println(list1);
        // 4.测试长度  有多少个元素
        System.out.println(list1.size());

        // 5.重写  有返回值，返回zs
        System.out.println(list1.set(0, "zs programmer"));
        System.out.println(list1);
    }
}
