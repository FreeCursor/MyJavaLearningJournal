package Learn.Exercise.Day08E3;

public class Movie {
    // Name Director
    String movieName;
    String director;
    String[] actors=new String[5];
    // 写一个方法给actor赋值
    public void initData() {
        actors[0] = "张三";
        actors[1] = "李四";
        actors[2] = "成龙";
    }
    public void show(){
        System.out.println(movieName);
        System.out.println(director);
        for(int i=0;i<actors.length;i++){
            System.out.println(actors[i]);
        }
        }

}
