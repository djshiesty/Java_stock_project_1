public class PriceDay {

    // Relatively simple. Doesn't need comments.

    private String date;
    private double closingPrice;

    public PriceDay (String date, double closingPrice) {

        this.date = date;
        this.closingPrice = closingPrice;

    }

    public String getDate () {

        return date;

    }

    public double getClose () {

        return closingPrice;

    }


    public String toString() {
        return "Date: " + date + " | Closing Price: " + closingPrice; // ToString
    }



}