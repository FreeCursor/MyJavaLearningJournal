package Review.Practice.P3;

public class P3 {
    private int studentNum;
    public void minus(int min){
        studentNum=studentNum-min;
    }
    public void plus(int max){
        studentNum=studentNum+max;
    }
    public void setStudentNum(int studentNum){
        this.studentNum=studentNum;
    }
    public void show(){
        System.out.println(studentNum);
    }

}
