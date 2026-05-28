package Learn.Study;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileText {
    // throws FileNotFoundException 不考察
    public static void main(String[] args) throws FileNotFoundException {
        // 加载
        File object =new File("test.txt");
        Scanner sc = new Scanner(object);

    }
}
