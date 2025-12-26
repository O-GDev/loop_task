import java.util.Scanner;
public class MultiplicationTable{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        for(int count = 1; count <=10; count++ ){
                int result = count*number;
                System.out.printf("%d X %d = %d", number,count,result);
            System.out.println();
        }
    }
}
