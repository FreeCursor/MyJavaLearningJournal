package Review.Sections.String;

public class String_Substring {
    public static void main(String[] args){
//        substring 的两种方法
        String oldStr="ABCDEF";
//        1. (1,2)类型的substring是从[1,2)       左含右不含
//        2. (1)类型的substring是从[1,最后一位]   左含
        String newStr=oldStr.substring(1,3)+"\t"+oldStr.substring(4);
        System.out.println(newStr);
    }
}
