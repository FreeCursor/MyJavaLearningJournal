package Learn.Exercise.Day08E2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 面向对象登录程序
        // users 是每一个用户
        // 对象数组
        Userinfo[] users = new Userinfo[50];
        Userinfo info=new Userinfo();
        info.userName="phy";
        info.password="123456";
        users[0]=info;

        Scanner sc=new Scanner(System.in);
        System.out.println("Type in username:");
        String youName=sc.next();
        System.out.println("Type in password:");
        String youPassword=sc.next();

        // 默认登录失败
        boolean flag=false;
        // 判断登录是否成功
        for (Userinfo user : users) {
            if (user != null && user.userName.equals(youName) && user.password.equals(youPassword)) {
                //System.out.println("Success");
                flag = true;
                break;
            } /*else{
                System.out.println("Please check your username or password or sign up");
            }*/
        }
        if(flag) {
            System.out.println("Welcome "+youName);
        }else  {
            System.out.println("Failed");
        }
    }
}
