import java.util.Scanner;
public class GradeStudents{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int numberOfPassed = 0;
        int numberOfFailed = 0;
        while(numberOfPassed + numberOfFailed < 15){
            System.out.print("Enter student score: ");
            int score = input.nextInt();
            if(score < 45){
                numberOfFailed++;
            }else{
                numberOfPassed++;
            }
        }
        System.out.println("Number of passed student is " + numberOfPassed + " and the number of failed student is " + numberOfFailed );
    }
}
