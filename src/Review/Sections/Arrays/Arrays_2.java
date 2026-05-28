package Review.Sections.Arrays;

public class Arrays_2 {
//    两种for遍历
//    while 仅仅用于不知道元素个数的数组
    public static void main(String [] args){
//        For-loop 遍历
        int []arr= {4,5,6,7};
        int [] height={69,61,70,72,75};
        for (int i = 0; i<height.length; i++){
            System.out.print(height[i]+" ");
        }



//        For-each
        for(int i:arr){
            System.out.print(i+" ");
        }
//        for-each 等于这两行代码
        for(int i=0;i<arr.length;i++){
            int element=arr[i];
//            other code
        }

    }
}
