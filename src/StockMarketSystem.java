import java.util.*;

class Stock {

    String symbol;
    String company;
    double price;

    public Stock(String symbol, String company, double price) {
        this.symbol = symbol;
        this.company = company;
        this.price = price;
    }

    public void display() {
        System.out.println("Symbol : " + symbol);
        System.out.println("Company: " + company);
        System.out.println("Price  : $" + price);
        System.out.println("-------------------");
    }
}

public class StockMarketSystem {

    // Storing all stocks
    static ArrayList<Stock> stocks = new ArrayList<>();

    // Fast searching using symbol
    static HashMap<String, Stock> stockMap = new HashMap<>();

    // User watchlist
    static ArrayList<Stock> watchList = new ArrayList<>();

    // Recently viewed stocks
    static Stack<Stock> recentStocks = new Stack<>();

    // Stock updates queue
    static Queue<String> updates = new LinkedList<>();

    static Scanner input = new Scanner(System.in);

    // Add stock in system
    public static void addStock(Stock s) {
        stocks.add(s);
        stockMap.put(s.symbol, s);
    }

    // Show all stocks
    public static void showStocks() {

        System.out.println("\nAvailable Stocks:");

        for (Stock s : stocks) {
            s.display();
        }
    }

    // Search stock
    public static void searchStock() {

        System.out.print("Enter Stock Symbol: ");
        String symbol = input.next();

        Stock s = stockMap.get(symbol);

        if (s != null) {

            System.out.println("\nStock Found");
            s.display();

            recentStocks.push(s);

        } else {

            System.out.println("Stock not found.");
        }
    }

    // Add stock in watchlist
    public static void addWatchList() {

        System.out.print("Enter Stock Symbol: ");
        String symbol = input.next();

        Stock s = stockMap.get(symbol);

        if (s != null) {

            watchList.add(s);
            System.out.println("Added to Watchlist.");

        } else {

            System.out.println("Stock not found.");
        }
    }

    // Show watchlist
    public static void showWatchList() {

        System.out.println("\nMy Watchlist:");

        for (Stock s : watchList) {
            s.display();
        }
    }

    // Simulate stock updates
    public static void updatePrices() {

        Random r = new Random();

        for (Stock s : stocks) {

            double change = r.nextInt(20) - 10;
            s.price = s.price + change;

            updates.add(s.symbol + " updated.");
        }

        System.out.println("\nPrice Updates:");

        while (!updates.isEmpty()) {
            System.out.println(updates.poll());
        }
    }

    // Show top gainer
    public static void topGainer() {

        Stock best = stocks.get(0);

        for (Stock s : stocks) {

            if (s.price > best.price) {
                best = s;
            }
        }

        System.out.println("\nTop Performing Stock");
        best.display();
    }

    // Recently viewed stocks
    public static void recentView() {

        System.out.println("\nRecently Viewed:");

        Stack<Stock> temp = (Stack<Stock>) recentStocks.clone();

        while (!temp.isEmpty()) {
            temp.pop().display();
        }
    }

    public static void main(String[] args) {

        // Sample data
        addStock(new Stock("AAPL", "Apple", 180));
        addStock(new Stock("GOOG", "Google", 2800));
        addStock(new Stock("TSLA", "Tesla", 900));
        addStock(new Stock("MSFT", "Microsoft", 320));

        int choice;

        do {

            System.out.println("\n STOCK MARKET SYSTEM ");
            System.out.println("1. View Stocks");

            System.out.println("2. Search Stock");
            System.out.println("3. Add Watchlist");
            System.out.println("4. Show Watchlist");
            System.out.println("5. Update Prices");
            System.out.println("6. Top Gainer");
            System.out.println("7. Recently Viewed");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    showStocks();
                    break;

                case 2:
                    searchStock();
                    break;

                case 3:
                    addWatchList();
                    break;

                case 4:
                    showWatchList();
                    break;

                case 5:
                    updatePrices();
                    break;

                case 6:
                    topGainer();
                    break;

                case 7:
                    recentView();
                    break;

                case 8:
                    System.out.println("Program Closed.");
                    break;

                default:
                    System.out.println("Wrong Choice.");
            }

        } while (choice != 8);
    }
}