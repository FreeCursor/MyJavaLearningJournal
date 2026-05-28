package Learn.Study;

public class Day06Array7BinarySearch {
    public static void main(String[] args) {
        // 二分查找
        // 找左右边界
        // 不断更新左右边界


        /* 提前定义
        System.out.println("Type in the number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();   56
        */
        // 随机
        double ranTemp=Math.random();
        int num=(int)(ranTemp*100);
        // 定义边界
        int left=1;
        int right=100;
        int numOfTrial=1;
        while(left<=right){
            // 证明可以继续查找
            int mid =(left+right)/2;
            if(mid==num){
                System.out.println(mid+"猜对了"+"\t"+numOfTrial+"次");
                break;
            }
            // 猜大了
            if(num<mid){
                // 动态调整左右边界
                right=mid-1;
                System.out.println("猜大了"+"\t"+numOfTrial+"次");
            }
            else {
                left = mid + 1;
                System.out.println("猜小了"+"\t"+numOfTrial+"次");
            }
            numOfTrial++;
        }
    }
}
