package Review.Sections.ArrayList;
import java.util.ArrayList;

public class ArrayList_ {
    public static void main(String[] args) {
        int a[]=new int[100];
        // 1.添加
        //<>尖括号里是类型
        ArrayList<String> list=new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王二");
        System.out.println(list);

        // 2.在指定位置添加
        list.add(1,"Tom");
        System.out.println(list);

        // 3.删除
        list.remove(3);
        System.out.println(list);
        list.remove("李四");
        System.out.println(list);
        // 删除会有返回，返回boolean类型（是否存在输入的内容）
        System.out.println(list.remove("张三"));

        // 4. 测试长度
        System.out.println(list);
        System.out.println(list.size());

        // 5.覆写
        list.set(0,"Henry");
        System.out.println(list);
        // 这个set会返回元素 （）
        System.out.println(list.set(0, "Robert"));

    }
}
