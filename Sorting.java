import java.util.Scanner;

/**
 * Program Description
 * Using nested ifs to display three numbers in increasing order
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/21/2025
 */

public class Sorting
{
    public static void main (String[] args){
        //int vars for each number (ie n1) and ints for low, med, high
        int n1;
        int n2;
        int n3;
        
        int low;
        int med;
        int high;
        //Create a Scanner object
        Scanner Keyboard = new Scanner(System.in);
        //create an input message and use Scanner object collect 3 numbers to be sorted
        System.out.print("First number: ");
        n1 = Keyboard.nextInt();
        
        System.out.print("Second number: ");
        n2 = Keyboard.nextInt();
        
        System.out.print("Third number: ");
        n3 = Keyboard.nextInt();

        ////Look for when n1 is smallest section
        if ((n1<= n2) && (n1<= n3)) { 
            low = n1;
            //figure out if n2 is smaller or equal to n3, 
            if (n2 <= n3) {
                med = n2;
                high = n3;
            }
            else {
                med = n3;
                high = n2;
        }
    }
        
        ////Above n1 is smallest, now we need to figure out when n2 is smallest section
         else if ((n2<= n1) && (n2 <= n3)) {
            low = n2;
            if (n1 <= n3) { 
                med = n1;
                high = n3;
            } 
            else {
                med = n3;
                high = n1;
        }
        
        ////Above are n1 and n2 smallest sections.  Therefore, by default (else) only n3 is left to be the smallest
    } 
        else {// n3 is smallest
            low = n3;
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } 
            else {
                med = n2;
                high = n1;
        }  
    }
        //Message that says - The inputs sorted smallest to largest are: <low> <med> <high>
        System.out.println("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);
    }
}
