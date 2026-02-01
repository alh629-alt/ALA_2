import java.io.*;
import java.util.Scanner;

/**
 * Represents an airplane with a seat map.
 * Manages seat reservations, freeing seats, and file I/O operations.
 */
public class Airplane {

    private char[][] seatMap;

    /**
     * Default constructor.
     * Creates a 9x8 seat map and initializes all elements to '.'.
     * 
     */
    public Airplane() {
        seatMap = new char[9][8];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 8; j++) {
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * Constructor that initializes the map from a file.
     * @param filename The name of the file to read the seat map from.
     * 
     */
    public Airplane(String filename) {
        seatMap = new char[9][8];
        readMap(filename);
    }

    /**
     * Reads the seat map data from a file.
     * If file is not found, initializes map with '.'
     * @param filename The file to read from.
     * 
     */
    private void readMap(String filename) {
        File file = new File(filename);
        Scanner readFile = null;

        try {
            readFile = new Scanner(file);
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    if (readFile.hasNext()) {
                        String token = readFile.next();
                        seatMap[i][j] = token.charAt(0);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // If file not found, fill with free seats
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    seatMap[i][j] = '.';
                }
            }
        } finally {
            if (readFile != null) {
                readFile.close();
            }
        }
    }

    /**
     * checks if a seat number is valid format (e.g., "1A", "9H").
     * @param seatNumber The seat string to check.
     * @return true if valid.
     * @throws InvalidSeatException if the format is invalid.
     * 
     */
    private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException {
        // Matches 1 digit (1-9) followed by 1 letter (A-H)
        if (!seatNumber.matches("[1-9][A-H]")) {
            throw new InvalidSeatException("Invalid seat number (row [1-9] column [A-H]). Please try again."); 
        }
        return true;
    }

    /**
     * Reserves a specific seat.
     * @param seatNumber The seat to reserve (e.g., "1A").
     * @return true if reserved successfully, false if already occupied.
     * @throws InvalidSeatException if the seat number format is invalid.
     * 
     */
    public boolean reserveSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        
        int row = seatNumber.charAt(0) - '1'; 
        int col = seatNumber.charAt(1) - 'A';

        if (seatMap[row][col] == '.') {
            seatMap[row][col] = 'X';
            return true;
        }
        return false;
    }

    /**
     * Frees a specific seat.
     * @param seatNumber The seat to free (e.g., "1A").
     * @return true if freed successfully, false if already free.
     * @throws InvalidSeatException if the seat number format is invalid.
     * 
     */
    public boolean freeSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);
        
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';

        if (seatMap[row][col] == 'X') {
            seatMap[row][col] = '.';
            return true;
        }
        return false;
    }

    /**
     * Saves the current seat map to a file.
     * @param filename The file to write to.
     * 
     */
    public void saveMap(String filename) {
        File file = new File(filename);
        PrintWriter writeFile = null;

        try {
            writeFile = new PrintWriter(file);
            
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    writeFile.print(seatMap[i][j] + " ");
                }
                writeFile.println(); // Use println for new line
            }
            writeFile.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error in writing to file.");
        }
    }

    /**
     * Returns a string representation of the seat map
     * @return Formatted string of the map.
     * 
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        // Add Header
        sb.append("\tA\tB\tC\tD\tE\tF\tG\tH\n");
        
        for (int i = 0; i < 9; i++) {
            sb.append((i + 1) + "\t"); // Row Number
            for (int j = 0; j < 8; j++) {
                sb.append(seatMap[i][j] + "\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}