package Learn.Exercise.Study;

public class BankAccount {
    String owner;    // 户主
    double balance;  // 余额

    // 方法 1：存款（有参数，无返回值）
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(owner + " 存入了: " + amount);
        }
    }

    // 方法 2：取款（有参数，有返回值）
    // 返回 boolean 表示是否取款成功
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;  // 取款成功
        } else {
            System.out.println("余额不足！");
            return false; // 取款失败
        }
    }

    // 方法 3：查询余额（无参数，有返回值）
    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        // 创建对象（变量）
        BankAccount myAcc = new BankAccount();
        myAcc.owner = "张三";
        //myAcc.balance = 100;

        // 调用方法
        myAcc.deposit(1000.0);

        boolean success = myAcc.withdraw(500.0);
        if (success) {
            System.out.println("剩余余额: " + myAcc.getBalance());
        }
    }
}
