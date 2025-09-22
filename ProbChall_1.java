import java.util.Scanner;

/**
 * ProbChall_1
 * Creating an application that converts the numbers 1-3 to roman numerals
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/20/2025
 */
public class ProbChall_1{
    public static void main (String[] args){
        //create an int to be used for the switch
        int number;
        //Create a Scanner object tied to the keyboard
        Scanner Keyboard = new Scanner(System.in);
        //Message to the user, what do you want them to enter
        System.out.print("Enter A Number Between 1 and 3: ");
        //Use Scanner object to assign value to int created above
        number = Keyboard.nextInt();
        
        switch(number){
            case 1:
                System.out.println("1 in Roman Numerals is: I");
                break;
                
            case 2:
                System.out.println("2 in Roman Numerals is: II");
                break;
                
            case 3:
                System.out.println("3 in Roman Numerals is: III");
                break;
            
            ////What can you use as a catch all if the user does not enter a number from 1->3
            default:
                System.out.println("Input invalid. Must be between 1->3");
                break;
        }
    }
}
