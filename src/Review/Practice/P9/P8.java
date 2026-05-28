package Review.Practice.P9;

public class P8 {
    public static void main(String[] args) {
        String a="Sing the song";
        String b="ng";
        int x = a.indexOf(b);
        while (x >= 0) {
//      第一次   Si the song
//
            a = a.substring(0, x) + a.substring(x + b.length());
            x = a.indexOf(b);
        }
        System.out.println(a);
    }
}
