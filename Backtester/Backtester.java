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

    public void run(int shortWin, int longWin) {

        double cash = 10000;
        double shares = 0;
        boolean holding = false;

        for (int i = longWin - 1; i < data.size(); i++) {

            double price = data.get(i).getClose();
            double shortMA = movingAverage(i, shortWin);
            double longMA = movingAverage(i,longWin);

            if (shortMA > longMA && ! holding) {
                shares = cash/price; //If the Short moving average is larger than long moving average and NOT the holding, then BUYYYY!
                cash = 0;
                holding = true;
                System.out.println("Buy " + data.get(i).getDate() + " AT " + price);
            }

            else if (shortMA < longMA && holding) {
                cash = shares *price; //Make me Liquid Jamie...
                shares = 0;
                holding = false;
                System.out.println("Sell " + data.get(i).getDate() + " AT " + price);
            }


        }

        if (holding) {
            cash = shares*data.get(data.size() - 1).getClose(); //Cash is the shares times the price of yesterdays close
        }
        System.out.println("Final Value: " + cash);
    }

}