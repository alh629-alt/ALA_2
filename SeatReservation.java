import java.util.Scanner;

/**
 * Main class to run the Airplane Seat Reservation program.
 * Handles user menu and interactions.
 * 
 */
public class SeatReservation {

    /**
     * Main method to execute the program operations.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Create instance using second constructor
        Airplane plane = new Airplane("seatmap.txt");
        
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;

        // Display seat map
        System.out.println(plane.toString());

        while (choice != 3) {
            // Display menu
            System.out.println("Please select an operation:");
            System.out.println("1: Reserve a seat");
            System.out.println("2: Free a seat");
            System.out.println("3: Quit");
            
            if(keyboard.hasNextInt()){
                 choice = keyboard.nextInt();
            } else {
                keyboard.next(); // clear bad input
                continue;
            }

            if (choice == 1 || choice == 2) {
                // Prompt for seat number
                System.out.println("Enter a seat number:");
                String seatNum = keyboard.next();

                // Try block for operations
                try {
                    if (choice == 1) {
                        if (plane.reserveSeat(seatNum)) {
                            System.out.println("Seat " + seatNum + " successfully reserved.");
                        } else {
                            System.out.println("Seat " + seatNum + " already reserved.");
                        }
                    } else if (choice == 2) {
                        if (plane.freeSeat(seatNum)) {
                            System.out.println("Seat " + seatNum + " successfully freed.");
                        } else {
                            System.out.println("Seat " + seatNum + " already freed.");
                        }
                    }
                    // Redisplay map after valid operation
                    System.out.println(plane.toString());

                } catch (InvalidSeatException e) {
                    // Handle exception
                    System.out.println(e.getMessage());
                }
            } else if (choice == 3) {
                // Save map on quit
                plane.saveMap("seatmap.txt"); 
                System.out.println("Thank you for using my airplane seat reservation program");
            }
        }
        keyboard.close();
    }
}