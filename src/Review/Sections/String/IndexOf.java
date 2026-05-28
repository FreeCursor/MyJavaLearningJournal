package Review.Sections.String;

public class IndexOf {
    public static void main(String[] args) {
        String str = "dabc abd cab abub bu";
        int index = str.indexOf("ab");
        System.out.println(index);
        System.out.println(str.lastIndexOf("ab"));
        System.out.println();
        while(index != -1){
            index=str.indexOf("ab",index+1);
            System.out.println(index);
        }
    }
}
