import java.util.Scanner;
public class AstericsTriangle{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of asterics: ");
        int numberOfAsterics = input.nextInt();
        for(int count = 1; count <=numberOfAsterics; count++ ){
            for(int index = 1;index<=count;index++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
