package Review.Sections.TwoDarray;

public class EachFor {
    public static void main(String[] args) {
        int [][]matrix = {{1,2,3},{4,5,6}};
//        []row 都是行
        for (int []row: matrix) {
            for (int column: row) {
                System.out.print(column+" ");
            }
            System.out.println();
        }
    }
}
