package Review.Sections.String;

public class StringReview{
    public static void main(String[] args){
        String str1 ="hello";
        System.out.println(7+7+ str1 +7+29);
        System.out.println("\n");
        str1 ="world";
        System.out.println("world"==str1); //虽然可以运行，但是不应该这么写
        System.out.println("world".equals(str1));
        String str2 ="world";
        System.out.println(str1== str2.intern());// intern 查找在常量池内的“world”

        // null 不可以用 .equals 但是可以调换顺序使用
        // 空的不可以用·equals来比较
        String str3=null;
//        System.out.println(str3.equals(str2));
        System.out.println("abc".equals(str3));

//        大小写转化\ 忽视大小写
        String str4="ABC";
        System.out.println("abc".equals(str4.toLowerCase()));
        System.out.println("abc".equalsIgnoreCase(str4));

        String str5="ABC";
        System.out.println(str5.startsWith("A"));
        System.out.println(str5.endsWith("A"));


        String name="hello";
        // name.length
        System.out.println(name.substring(1,2));// 从一开始,二结束二不包含

        // 获取位置
        int index=name.indexOf("h");
        int index2=name.lastIndexOf("h");
        System.out.println(index+"\n");
        System.out.println(index2);
     }
}