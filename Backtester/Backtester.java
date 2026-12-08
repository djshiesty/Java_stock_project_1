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
                String[] parts = line.split(",");    // Splits the date and close into two where "," is.       
                String date = parts[0];              // Date is now the 0th index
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

    private double round (double x) {
        return Math.round(x*100) / 100.0;
    }

    public void run(int shortWin, int longWin) {

        double cash = 10000;
        double shares = 0;
        boolean holding = false;

        int trades = 0;
        int wins = 0;
        double buyPrice = 0;

        double peak = 10000;
        double maxDrawdown = 0;
        double holdPeak = 0;
        double holdingMaxDrawdown = 0;

        for (int i = longWin - 1; i < data.size(); i++) {

            double price = data.get(i).getClose();
            double shortMA = movingAverage(i, shortWin);
            double longMA = movingAverage(i,longWin);

            if (shortMA > longMA && ! holding) {
                shares = cash/price; //If the Short moving average is larger than long moving average and NOT the holding, then BUYYYY!
                cash = 0;
                holding = true;
                buyPrice = price;
                System.out.println("Buy " + data.get(i).getDate() + " AT " + price);
            }

            else if (shortMA < longMA && holding) {
                cash = shares *price; //Make me Liquid Jamie...
                shares = 0;
                holding = false;
                trades++;
                if (price > buyPrice) {
                    wins++;
                }
                System.out.println("Sell " + data.get(i).getDate() + " AT " + price);
            }

            double value = cash;
            
            if (holding) {
                value = shares * price;
            }

            if (value > peak) {
                peak = value;
            }

            double drop = (peak-value)/peak * 100;

            if (drop > maxDrawdown) {
                maxDrawdown = drop;
            }
            
            if (price > holdPeak) {
                holdPeak=price;
            }

            double holdDrop = (holdPeak-price)/holdPeak * 100; //Same as double drop section
            if (holdDrop > holdingMaxDrawdown) {
                holdingMaxDrawdown = holdDrop;
            }

        }

        double winRate = (double) wins / trades * 100;

        if (holding) {
            cash = shares*data.get(data.size() - 1).getClose(); //Cash is the shares times the price of yesterdays close
        }

        double strategyReturn = (cash-10000) / 10000 * 100;
        double startPrice = data.get(longWin-1).getClose();
        double endPrice = data.get(data.size() -1).getClose();
        double holdValue  = 10000 / startPrice*endPrice;
        double holdReturn = (holdValue - 10000) / 10000 * 100;

        System.out.println("STRATEGY: $" + round(cash) + " (" + round(strategyReturn) + "%)");
        System.out.println("Buy and Hold: $" + round(holdValue) + " (" + round(holdReturn) + "%)");
        System.out.println("Trades: " + trades + " | Win rate: " + round(winRate) + "%");
        System.out.println("Maximum Drawdown: Strategy - " + round(maxDrawdown) + "% | Buy and Hold - " + round(holdingMaxDrawdown) + "%");


    }

}