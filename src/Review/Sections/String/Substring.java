package Review.Sections.String;

public class Substring {
    public static void main(String[] args) {
//        1.length
        String str1="hello world";
        System.out.println(str1.length());
//        2.indexOf
        String str2="hello world. I like AP CSA";
        System.out.println(str2.indexOf(str1));
        System.out.println(str2.indexOf("I"));
        System.out.println(str2.indexOf("l"));
        System.out.println(str2.indexOf("q"));
//        3.substring
        System.out.println(str1.substring(5));
        System.out.println(str2.substring(5,7));
        System.out.println(str1.substring(11));
        System.out.println("1");
//        4.equals
        if(str1.equals(str2)){
            System.out.println(true);
        }
//        5.split
        String []word=str1.split(" ");
        for(String s:word){
            System.out.print(s+" ");
        }
//        6.+
        String a="abc";
        System.out.println(7+7);
        System.out.println(a+7+7+8+1);
    }
}
