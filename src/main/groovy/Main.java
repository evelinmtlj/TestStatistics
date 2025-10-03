import java.sql.SQLOutput;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){
// create random numbers here
        int[] scores =  { 55,44,20,30,65,70,66,2999,101,106};



        int highScore = 0;
        int lowest = 100;
        int sum = 0;


        for(int score: scores) {
            highScore = Math.max(highScore, score);
            lowest = Math.min(lowest, score);


             }

double average = Arrays.stream(scores).average().getAsDouble();
             System.out.println("The new highest is:" + highScore);
            System.out.println("The new lowest is: " + lowest);
        System.out.println("The average is: " + average);
         }













    }

