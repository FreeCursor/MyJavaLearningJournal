package Review.Sections.Sort;

public class SelectionSort {
    public static void main(String[] args) {
        int []arr = {29, 10, 14, 37, 13};
        for(int j:arr){
            System.out.print(j+" ");
        }
        System.out.println();
//       selection sort 内外两个循环，内部走得快，从1到尾，外部慢一步，从0到尾-1
//        若是外部的数值
        for (int j = 0; j < arr.length - 1; j++) {
            int minIndex = j;
            for (int k = j + 1; k < arr.length; k++) {
                if (arr[k] < arr[minIndex]) {
                    minIndex = k;
                }
            }
            int temp = arr[j];
            arr[j] = arr[minIndex];
            arr[minIndex] = temp;

            for(int i: arr){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
