import java.util.Scanner;

/**
 * Program Description
 * Creating a program that reads a String from the keyboard that tests whether the date is valid.
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.1
 * @since 9/21/2025
 */

public class ValidDate {
    public static void main(String[] args) {
        //int vars for month, day, year
        int month;
        int day;
        int year;
        //String vars for temp, output
        String temp;
        String output;
        //Create a Scanner object
        Scanner keyboard = new Scanner(System.in);
        //Update delimiter to "/"
        keyboard.useDelimiter("/");
        //create a blank output, output = "";
        output = "";
        //Message to have users enter date in mm/dd/yyyy format
        System.out.println("Enter Date (mm/dd/yyyy): ");
        //use Scanner object to assign month
        month = keyboard.nextInt();
        //use Scanner object to assign day
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1);  //ie, assigns "2022" to temp, if /2022 is in the buffer!
        //use Integer wrapper class to convert temp to int, year = Integer.parseInt(temp)
        year = Integer.parseInt(temp);
        //create an isValid flag set to false;
        boolean isValid = false;
        //// Create if-else if to look for when:
        //// Section 1, day is less than 1
        if (day < 1) {
            output = "Can never have less than 1 day in a month.";
        }
        //// Section 2, day is larger than 31
        else if (day > 31) {
            output = "Can never have more than 31 days in a month.";
        }
        //// Section 3, between 1 and 31 days, can use a switch that evaluates months with intentional bleed through
        else {
            switch (month) {
                //// Cases for all 31-day months
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    if (day <= 31) {
                        isValid = true;
                    } else {
                        output = "Can never have more than 31 days in this month.";
                    }
                    break;
                //// Cases for all 30-day months
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day <= 30) {
                        isValid = true;
                    } else {
                        output = "Can never have more than 30 days in this month.";
                    }
                    break;
                //// This is February
                case 2:
                    boolean isLeapYear = (year%400==0) || (year%4==0&&!(year%100==0));
                    
                    if (isLeapYear) { ////use isLeapYear flag
                        if (day <= 29) {
                            isValid = true;
                        } else {
                            output = "Can never have more than 29 days in a leap year.";
                        }
                    } else { //// non-leap year
                        if (day <= 28) {
                            isValid = true;
                        } else {
                            output = "Can never have more than 28 days in a non-leap year.";
                        }
                    }
                    break;
                ////end case 2:
                // Default case if month is not between 1 and 12
                default:
                    output = "Months must be between 1 and 12.";
            } // End of switch
        } // End of else section for multi-branch if-else if
        
        //// Output section using isValid flag
        if (isValid) { // if isValid is true, this will run
            System.out.println(month + "/" + day + "/" + year + " is valid.");
        } else {
            System.out.println(month + "/" + day + "/" + year + " is NOT valid. " + output);
        }
    } //// end main
} //// end class
