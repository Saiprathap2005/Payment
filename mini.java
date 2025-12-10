import java.util.Scanner;

abstract class processPaymentpayment
{
    protected double amount;

    public processPaymentpayment(double amount) 
    {
        this.amount = amount;
    }

    public abstract void processPayment();
}

class CreditCard extends processPaymentpayment
{
    private String cardnumber;
    private String cardholdername;
    private String expirydate;

    public CreditCard(double amount, String cardnumber, String cardholdername, String expirydate)
    {
        super(amount = (amount + amount * 0.1));
        this.cardnumber = cardnumber;
        this.cardholdername = cardholdername;
        this.expirydate = expirydate;
    }

    public void processPayment()
    {
        System.out.println("\n--- Credit Card Transaction Details ---");
        System.out.println("Final Amount Charged (incl. 10% fee): $" + amount);
    }
}

class DebitCard extends processPaymentpayment
{
    private String cardnumber;
    private String cardholdername;
    private String expirydate;

    public DebitCard(double amount, String cardnumber, String cardholdername, String expirydate)
    {
        super(amount = (amount + amount * 0.05));
        this.cardnumber = cardnumber;
        this.cardholdername = cardholdername;
        this.expirydate = expirydate;
    }

    public void processPayment() {
        System.out.println("\n--- Debit Card Transaction Details ---");
        System.out.println("Final Amount Charged (incl. 5% fee): $" + amount);
    }
}

class UPI extends processPaymentpayment
{
    private String UPIid;

    public UPI(double amount, String UPIid)
    {
        super(amount = (amount + amount * 0.02));
        this.UPIid = UPIid;
    }

    public void processPayment() {
        System.out.println("Final Amount Charged (incl. 2% fee): $" + amount);
    }
}

class NetBanking extends processPaymentpayment
{
    private String bankname;
    private int netid;

    public NetBanking(double amount, String bankname, int netid)
    {
        super(amount = (amount + amount * 0.07));
        this.bankname = bankname;
        this.netid = netid;
    }

    public void processPayment() {
        System.out.println("\n--- NetBanking Transaction Details ---");
        System.out.println("Final Amount Charged (incl. 7% fee): $" + amount);
    }
}


public class mini
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base payment amount: ");
        double baseAmount = sc.nextDouble();
        sc.nextLine(); 

        System.out.print("Enter The payment type (CreditCard, DebitCard, UPI, NetBanking): ");
        String type = sc.nextLine(); 

        processPaymentpayment finalPayment = null; 

        if (type.equalsIgnoreCase("Creditcard"))
        {
            System.out.print("Enter card number: ");
            String cardNumber = sc.next();
            System.out.print("Enter card holder name: ");
            String cardHolderName = sc.next();
            System.out.print("Enter expiry date: ");
            String expiryDate = sc.next();
            
            finalPayment = new CreditCard(baseAmount, cardNumber, cardHolderName, expiryDate);
        }
        
        else if (type.equalsIgnoreCase("Debitcard"))
        {
            System.out.print("Enter card number: ");
            String cardNumber = sc.next();
            System.out.print("Enter card holder name: ");
            String cardHolderName = sc.next();
            System.out.print("Enter expiry date: ");
            String expiryDate = sc.next();
       
            finalPayment = new DebitCard(baseAmount, cardNumber, cardHolderName, expiryDate);
        }

        else if (type.equalsIgnoreCase("UPI"))
        {
            System.out.print("Enter UPI ID: ");
            String upiId = sc.next();
            
            finalPayment = new UPI(baseAmount, upiId);
        }

        else if (type.equalsIgnoreCase("NetBanking"))
        {
            System.out.print("Enter bank name: ");
            String bankName = sc.next();
            System.out.print("Enter net banking ID: ");
            int netId = sc.nextInt();
            
            finalPayment = new NetBanking(baseAmount, bankName, netId);
        }
        else
        {
            System.out.print("Invalid payment type entered.");
        }
        
        sc.close();
        
        if (finalPayment != null) {
            finalPayment.processPayment();
        }
    }
}
