package Review.Sections.String;

public class String_Split {
    public static void main(String[] args){
        String sentence="we like AP CSA";
        String []words=sentence.split(" ");
        for(String s:words){
            System.out.print(s+"-");
        }
        System.out.println();
        String str1="Robust_Athlete";
        String []words2=str1.split("_");
        for(String i:words2){
            System.out.print(i+" ");
        }
        String str2="Athlete";
        String []words3=str2.split("_");
    }
}
