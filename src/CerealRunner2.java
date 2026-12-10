import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * CerealRunner2 - CSV File Parser
 *
 * Activity 2: Complete this class to read cerealSubset.csv
 *
 * Goal: Read the CSV file and create Cereal objects for each row
 * Expected output: "76 records created."
 */
public class CerealRunner2 {
    // Declare your instance variable here
    // You need an ArrayList to store Cereal objects
    private ArrayList<Cereal> cereals;


    /**
     * Constructor - reads the CSV file and populates the cereals ArrayList
     *
     * Steps:
     * 1. Initialize your ArrayList
     * 2. Create a File object for "cerealSubset.csv"
     * 3. Create a Scanner to read from that file
     * 4. Loop while the scanner has more lines
     * 5. For each line:
     *    - Split by comma
     *    - Parse the values (use Integer.parseInt and Double.parseDouble)
     *    - Create a Cereal object
     *    - Add to ArrayList
     * 6. Close the scanner
     * 7. Handle FileNotFoundException with try-catch
     */
    public CerealRunner2() {
        //init our container
        cereals = new ArrayList<>();
        
        //error handling
        try{
            File f = new File("cerealSubset.csv");
            Scanner s = new Scanner(f);
            while(s.hasNextLine()){
                String line = s.nextLine();
                if(line.isBlank()) continue;
                ///loop as long as there is another line to read
                 String[] row = line.split(",");
                // split by comma breaks
                // insert each row into our cereal's collection as a smart object
                cereals.add(new Cereal(row[0], Integer.parseInt(row[1]), Integer.parseInt(row[2]),
                        Integer.parseInt(row[3]), Double.parseDouble(row[4])));
            }
            // clean up
            s.close();

        } catch(FileNotFoundException e){
            System.out.println("No file found");
        }
        


    }

    /**
     * Getter method for the cereals ArrayList
     */
    public ArrayList<Cereal> getCereals() {
        return cereals;  
    }

    /**
     * Main method - creates runner and prints number of records
     */
    public static void main(String[] args) {
        // Create a CerealRunner2 object
        CerealRunner2 app = new CerealRunner2();

        // Print the number of records created
        // Should output: "76 records created."
        System.out.println(app.getCereals().size() + " records created.");

    }
}
