package Learn.Study;

import java.util.Scanner;

public class EuclideanAlgorithmCommonDivisor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("请输入两个整数（空格隔开）：");
        int a = input.nextInt();
        int b = input.nextInt();

        // 核心逻辑：欧几里得迭代算法
        while (b != 0) {
            int temp = a % b; // 取余数
            a = b;            // 辗转相除：原来的除数变成被除数
            b = temp;         // 原来的余数变成除数
        }

        // 当 b 等于 0 时，剩下的 a 就是最大公约数
        System.out.println("最大公约数是：" + a);
    }
}
