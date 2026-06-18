import java.util.*;
class Billsprint{
  public static void main(String args[]){
    Scanner input = new Scanner(System.in);
    
    

    System.out.println("\n================================================================================== \n");

    System.out.println("            _                            _          _               _");
    System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
    System.out.println(" \\ \\  /\\  / /| | ___ ___  _  ___   ___  | |_ ___    _| \\  / |  _ _ | |_");
    System.out.println("  \\ \\/  \\/ / _ \\ |/ / _ \\| '_ '_  \\ / _ \\ | / _ \\  | | |\\/| |/ _' | '| |");
    System.out.println("   \\  /\\  /  / | (_| (_) | | | | | |  / | || ( ) | | | |  | | (_| | |  | |_");
    System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___| \\___\\___/  |_|_|  |_|\\__,_|_|   \\__| \n");

    System.out.println("\n================================================================================== \n");
    
    

    // Customer details
    
    System.out.print("Enter Customer Phone NO : ");
    String customerPhoneNo = input.nextLine();

    System.out.print("Enter Customer Name : ");
    String customerName = input.nextLine();

    System.out.println("\n================================================================================== \n");

    System.out.print("\nBasmathi Qty(Kg) : ");
    int basmathiQTY = input.nextInt();   

    System.out.print("\nDhal Qty(Kg) : ");
    int dhalQTY = input.nextInt();

    System.out.print("\nSugar Qty(Kg) : ");
    int sugarQTY = input.nextInt();

    System.out.print("\nHighland Qty : ");
    int highlandQTY = input.nextInt();

    System.out.print("\nYoghurt Qty : ");
    int yoghurtQTY = input.nextInt();

    System.out.print("\nFlour Qty(Kg) : ");
    int flourQTY = input.nextInt();

    System.out.print("\nSoap Qty : ");
    int soapQTY = input.nextInt();

    // Prices
    
    double basmathiPrice = 250.00;
    double dhalPrice = 180.00;
    double sugarPrice = 150.00;
    double highlandPrice = 1200.00;
    double yoghurtPrice = 300.00;
    double flourPrice = 120.00;
    double soapPrice = 800.00;

    // Totals
    
    double basmathiTotal = basmathiPrice * basmathiQTY;
    double dhalTotal = dhalPrice * dhalQTY;
    double sugarTotal = sugarPrice * sugarQTY;
    double highlandTotal = highlandPrice * highlandQTY;
    double yoghurtTotal = yoghurtPrice * yoghurtQTY;
    double flourTotal = flourPrice * flourQTY;
    double soapTotal = soapPrice * soapQTY;

    double total = basmathiTotal + dhalTotal + sugarTotal + highlandTotal + yoghurtTotal + flourTotal + soapTotal;

    double discount = total * 0.1;
    double price = total - discount;

    // Receipt
    
    System.out.printf("| #Tel  : %-31s|\n", customerPhoneNo);
    System.out.printf("| #Name : %-31s|\n", customerName);

    System.out.printf("| #Basmathi | %-8d | %-11.2f | %-13.2f |\n", basmathiQTY, basmathiPrice, basmathiTotal);
    System.out.printf("| #Dhal      | %-8d | %-11.2f | %-13.2f |\n", dhalQTY, dhalPrice, dhalTotal);
    System.out.printf("| #Sugar     | %-8d | %-11.2f | %-13.2f |\n", sugarQTY, sugarPrice, sugarTotal);
    System.out.printf("| #Highland  | %-8d | %-11.2f | %-13.2f |\n", highlandQTY, highlandPrice, highlandTotal);
    System.out.printf("| #Yoghurt   | %-8d | %-11.2f | %-13.2f |\n", yoghurtQTY, yoghurtPrice, yoghurtTotal);
    System.out.printf("| #Flour     | %-8d | %-11.2f | %-13.2f |\n", flourQTY, flourPrice, flourTotal);
    System.out.printf("| #Soap      | %-8d | %-11.2f | %-13.2f |\n", soapQTY, soapPrice, soapTotal);

    System.out.printf("| Total      | %-16.2f |\n", total);
    System.out.printf("| Discount   | %-16.2f |\n", discount);
    System.out.printf("| Price      | %-16.2f |\n", price);

    input.close();
  }
}
