package Review.Sections;

import Review.Sections.String.StringReview;

public class DateType {
    public static void main(StringReview[] args) {
        int x=10;
        int y=x;
        x=20;
        System.out.println(y);

        String str1="hello";
        String str2=str1;
        str1="world";
        System.out.println(str2);
    }


}
