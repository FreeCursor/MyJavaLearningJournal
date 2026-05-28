package Learn.Study;

public class Day04LoopDoWhile {
    public static void main(String[] args) {
//        int z=0,m=0,r=0,i=0;
//        int n=0;
//        do{
//            z+=1;
//            m+=2;
//            r+=4;
//            n+=3;
//            if(z==m||z==r||m==r){
//                if(z==m&&z==r){
//                    n-=2;
//                }
//                else{
//                    n-=1;
//                }
//            }
//            i++;
//        }while(i<9);
//        System.out.println(n+1);
//        上面程序有问题
        int teacher,stu1,stu2;  // 3 位演员拍手问题
        teacher=stu1=stu2=1;
        int time=0,num=1;  //时间和观众听到的掌声数
        boolean flag=false; // 有没有人拍手
        do{
            flag=false;
            time++;
            // 时间动，时间轴
            if(teacher<10){
                teacher++;
                flag=true;
            }
            if(stu1<10&&time%2==0){
                stu1++;
                flag=true;
            }
            if(stu2<10&&time%4==0){
                stu2++;
                flag=true;
            }
            if(flag==true){
                // 这一秒有人拍手
                num++;
            }
        }while(teacher+stu1+stu2<30);
        System.out.println(num);

    }
}
