package Review.Sections.ArrayList;

import java.util.ArrayList;

public class ArrayList_2_ArrayListJump {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<String>();
//        1.解决方法，只有不符合条件才会继续，符合条件删除+读取再循环
        int i=0;
        while(i<words.size()){
            String word = words.get(i);
            if (word.length()<4){
                words.remove(i);
            }else {
            i++;
            }
//            2，使用原地踏步的方法，for(i++)，for loop里i--，重新读一遍当前元素
        }
    }
}
