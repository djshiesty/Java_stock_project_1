import java.io.File;
import java.io.FileNotFoundException; //Imports. Needed for this class
import java.util.Scanner;
import java.util.ArrayList;

public class Backtester {

    private ArrayList<PriceDay> data;

    public Backtester () {

        data = new ArrayList<PriceDay>();

    }

    public void loadData(String fileName) throws FileNotFoundException {

        File file = new File(fileName);       // points Java at the file
        Scanner reader = new Scanner(file);
        reader.nextLine();                    // skips "date,Close"

        while (reader.hasNextLine()) {        // keeps going until no lines are left
            String line = reader.nextLine();  
            if (line.length() > 0) {          
                String[] parts = line.split(",");    // Splits the date and name into two where "," is.       
                String date = parts[0];              // Date is now the 1st index
                double close = Double.parseDouble(parts[1]); //Very difficult. Used google to figure out how to do this.
                data.add(new PriceDay (date,close));

            }
        }
        reader.close();



    }

    public double movingAverage(int end, int window) {

        double sum = 0;
        for (int i = end - window + 1; i < end + 1; i++) {
            sum += data.get(i).getClose(); //not add because sum is a number or primitive
        }
        return sum / window; //The Window is how many days.
    }

    public ArrayList<PriceDay> getData () {

        return data;

    }

}