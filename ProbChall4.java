import java.util.Scanner;

/**
 * Creating a program that reads 3 exam scores to determine
 * the average and letter grade.
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/20/2025
 */
public class ProbChall4
{
    public static void main (String[] args){
        //int vars for 3 exams (ie exam1)
        int exam1;
        int exam2;
        int exam3;
        //double var for avg
        double avg;
        //char var for grade    
        char grade;
        //get user input for each exam via Scanner.  
        Scanner Keyboard = new Scanner(System.in);
        //figure out average, make sure you generate a double by casting with (double) or using 3.0 in denominator
        System.out.print("Exam 1 Score: ");
        exam1 = Keyboard.nextInt();
        
        System.out.print("Exam 2 Score: ");
        exam2 = Keyboard.nextInt();
        
        System.out.print("Exam 3 Score: ");
        exam3 = Keyboard.nextInt();
        //Create Multibrach if-else if based on scores that sets appropriate letter grade (char) for each branch
        avg = (exam1 + exam2 + exam3) / 3.0;
        if (avg >= 90) {
            grade = 'A';
        } else if (avg >= 80) {
            grade = 'B';
        } else if (avg >= 70) {
            grade = 'C';
        } else if (avg >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        ////console output
        System.out.printf("Average: %.1f%n", avg);
        System.out.printf("Letter Grade: %c%n", grade);
        //Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line    
            
    }////end main
}////end class
