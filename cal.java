import java.util.Scanner;

public class WaterLevel{
    public static void main(String[] args){
        Scanner level= new Scanner(System.in);
        System.out.println("What is the water level? =");
        double lvl1=level.nextDouble();
        System.out.println("The current water level is=" +lvl1);
        if (lvl1>1000){
            System.out.println("Warning");
        }else{
            System.out.println("Normal");
        }
    }
}