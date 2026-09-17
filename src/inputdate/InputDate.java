/*Contributor 06/09/21 
 exercise 1 
 */
package inputdate;
import java.time.*;
import java.io.IOException;
import javax.swing.JOptionPane;
/**
 *
 * @author Contributor
 */
public class InputDate {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
            int year = Integer.parseInt(JOptionPane.showInputDialog("Enter a year"));//parse string into int for the year
            int month = Integer.parseInt(JOptionPane.showInputDialog("Enter a month"));//parse string into int for the month
            int day = Integer.parseInt(JOptionPane.showInputDialog("Enter a day"));//parse string into int for the day
            
            try
            {
                LocalDate inputDate = LocalDate.of(year, month, day);
                System.out.println("The input date is: " + inputDate);

                if(inputDate.isLeapYear())
                {
                    System.out.println("The input date is a leap year");//Tells if date is a leap year
                }  
            } 
            catch (DateTimeException d) // try and catch statement to save program if data is invalid
            {
                System.out.println("The input date is invalid");
            }
      }
        
    }
    

