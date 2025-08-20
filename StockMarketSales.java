package package1;
import java.util.*;
import java.io.FileWriter;

class MarketItems
{
	private int QAAPL=10;
	private int QGOOG=10;
	private int QTSLA=10;
	private double PAAPL=200.0;
	private double PGOOG=350.0;
	private double PTSLA=600.0;
    private double cash=80000.0;
    
    private List<String> history = new ArrayList<>();
    
	public double totalvalue()
	{
		return QAAPL*PAAPL+QGOOG*PGOOG+QTSLA*PTSLA+cash;
	}
	
	public void items()
	{
		System.out.println("                ");
		System.out.println("Current Maret Data");
		System.out.println("AAPL - Apple: $200.0");
		System.out.println("GOOG - Alphabet: $350.0");
		System.out.println("TSLA - Tesla: $600.0");
	}
	
	public void buyStock(String symbol,int quan)
	{
		symbol=symbol.toUpperCase();
		double totcost=quan*PAAPL;
		double totcost1=quan*PGOOG;
		double totcost2=quan*PTSLA;
		if(symbol.equals("APPLE"))
		{
			if(totcost<=cash)
			{
			this.QAAPL+=quan;
			this.cash-=quan*PAAPL;
			System.out.println("                ");
			history.add("Bought " + quan + " AAPL at $" + PAAPL);
			System.out.println("Bought "+quan+" of "+symbol);
			}
			else
			{
				System.out.print("Insufficient Cash Amount");
			}
		}
		else if(symbol.equals("GOOGLE"))
		{
			if(totcost1<=cash)
			{
			this.QGOOG+=quan;
			this.cash-=quan*PGOOG;
			
			System.out.println("                ");
			history.add("Bought " + quan + " GOOG at $" + PGOOG);
			System.out.println("Bought "+quan+" of "+symbol);
			}
			else
			{
				System.out.print("Insufficient Cash Amount");
			}
		}
		else if(symbol.equals("TESLA"))
		{
			if(totcost2<=cash)
			{
			this.QTSLA+=quan;
			this.cash-=quan*PTSLA;
			System.out.println("                ");
			history.add("Bought " + quan + " TSLA at $" + PTSLA);
			System.out.println("Bought "+quan+" of "+symbol);
			}
			else
			{
				System.out.print("Insufficient Cash Amount");
			}
		}
		else
		{
			System.out.println("                ");
			System.out.println("Invlid Stock Symbol");
		}
	}
	
	public void sellStock(String symbol,int quan)
	{
		symbol=symbol.toUpperCase();
		if(symbol.equals("APPLE"))
		{
			if(QAAPL>=quan)
			{
			this.QAAPL-=quan;
			this.cash+=quan*PAAPL;
			System.out.println("                ");
			history.add("Sold " + quan + " AAPL at $" + PAAPL);
			System.out.println("Sold "+quan+" of "+symbol);
			}
			else
			{
				System.out.println("                ");
				System.out.println("NOt Enogh Shares To Sell !!");
			}
		}
		else if(symbol.equals("GOOGLE"))
		{
			if(QGOOG>=quan)
			{
			this.QGOOG-=quan;
			this.cash+=quan*PGOOG;
			System.out.println("                ");
			history.add("Sold " + quan + " GOOG at $" + PGOOG);
			System.out.println("Sold "+quan+" of "+symbol);
			}
			else
			{
				System.out.println("                ");
				System.out.println("NOt Enogh Shares To Sell !!");
			}
		}
		else if(symbol.equals("TESLA"))
		{
			if(QTSLA>=quan)
			{
			this.QTSLA-=quan;
			this.cash+=quan*PTSLA;
			System.out.println("                ");
			history.add("Sold " + quan + " TSLA at $" + PTSLA);
			System.out.println("Sold "+quan+" of "+symbol);
			}
			else
			{
				System.out.println("                ");
				System.out.println("NOt Enogh Shares To Sell !!");
			}
		}
		else
		{
			System.out.println("                ");
			System.out.println("Invalid Stock Symbol");
		}
	}
	
	public void portFolio()
	{
		System.out.println("AAPL - Qty: "+this.QAAPL+" - "+"Value: $"+QAAPL*PAAPL);
		System.out.println("GOOG - Qty: "+this.QGOOG+" - "+"Value: $"+QGOOG*PGOOG);
		System.out.println("TSLA - Qty: "+this.QTSLA+" - "+"Value: $"+QTSLA*PTSLA);
		System.out.println("Cash: "+this.cash);
		System.out.println("Total Value: "+totalvalue());
	}
	public void showHistory() 
	{
		System.out.println("                ");
	    System.out.println("Transaction History:");
	    System.out.println("                ");
	    if (history.isEmpty())
	    {
	        System.out.println("No transactions yet.");
	    } 
	    else 
	    {
	        for(String record : history) 
	        {
	            System.out.println(record);
	        }
	    }
	}
	public void savePortfolioToFile() 
	{
	    try {
	        FileWriter writer = new FileWriter("portfolio.txt");
	        writer.write("AAPL: " + QAAPL + "\n");
	        writer.write("GOOG: " + QGOOG + "\n");
	        writer.write("TSLA: " + QTSLA + "\n");
	        writer.write("Cash: $" + cash + "\n");
	        writer.write("Total Value: $" + totalvalue() + "\n");
	        writer.close();
	        System.out.println("Portfolio saved to portfolio.txt");
	    }
	    catch (Exception e)
	    {
	        System.out.println("Error saving portfolio");
	    }
	}
	public void saveHistoryToFile()
	{
	    try {
	        FileWriter writer = new FileWriter("history.txt");
	        for (String record : history) 
	        {
	            writer.write(record + "\n");
	        }
	        writer.close();
	        System.out.println("Transaction history saved to history.txt");
	    }
	    catch (Exception e) 
	    {
	        System.out.println("Error saving history");
	    }
	}
}

public class StockMarketSales {

	public static void main(String[] args) {
		
		boolean running = true;
		MarketItems things = new MarketItems();
		Scanner input = new Scanner(System.in);

		System.out.println("1. View Market");
	    System.out.println("2. Buy Stock");
	    System.out.println("3. Sell Stock");
	    System.out.println("4. View Portfolio");
	    System.out.println("5. View Transaction History");
	    System.out.println("6. Exit");
	    System.out.println("7. Save Portfolio to File");
	    System.out.println("8. Save Transaction History to File");
	    
		while (running) 
		{
			System.out.println("              ");
		    System.out.print("Choose:");
		    int choose = input.nextInt();
		    input.nextLine();

		    if (choose == 1) 
		    {
		        things.items();
		    }
		    if (choose == 2) 
		    {
		        System.out.println("                  ");
		        System.out.print("Enter Stock Symbol To Buy: ");
		        String Buy = input.nextLine();
		        System.out.print("Enter Quantity: ");
		        int qty = input.nextInt();
		        input.nextLine();
		        things.buyStock(Buy, qty);
		    }
		    if (choose == 3) 
		    {
		        System.out.println("                  ");
		        System.out.print("Enter Stock Symbol To Sell: ");
		        String Sell = input.nextLine();
		        System.out.print("Enter Quantity: ");
		        int qty = input.nextInt();
		        input.nextLine();
		        things.sellStock(Sell, qty);
		    }
		    if (choose == 4)
		    {
		        System.out.println("                  ");
		        System.out.println("Portfolio of Sam");
		        things.portFolio();
		    }
		    if(choose==5)
		    {
		    	things.showHistory();
		    }
		    if (choose == 6) 
		    {
		        System.out.println("                ");
		        System.out.println("Exiting....");
		        running = false;
		    }
		    if (choose == 7) 
		    {
		        things.savePortfolioToFile();
		    }
		    if (choose == 8) 
		    {
		        things.saveHistoryToFile();
		    }
		}
	}

}
