import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Scanner in =new Scanner(System.in);
        System.out.print("输入学生人数：");
        int n =in.nextInt();
        int[] sc=new int[n];
        double a=0;
        for(int i=0;i<n;i++){
            System.out.print("输入第"+(i+1)+"个3成绩");
            sc[i]=in.nextInt();
            a+=sc[i];
        }
        double b=a/n;
        int max=sc[0],min=sc[0];
        for(int i=0;i<n;i++){
            if(sc[i]>max){
                max=sc[i];
            }
            if(sc[i]<min){
                min=sc[i];
            }
        }
        System.out.println("平均数："+b);
        System.out.println("最大值："+max);
        System.out.println("最小值："+min);
    }
}