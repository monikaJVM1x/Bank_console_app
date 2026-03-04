import java.util.*;
class Account{
    private int acc_no;
    private String name;
    private double balance;

    Account(int acc_no,String name)
    {
        this.acc_no=acc_no;
        this.name=name;
        this.balance=0.0;
    }
    public int getAcc_no()
    {
        return acc_no;
    }
    public String getName()
    {
        return name;
    }

    public double getBalance()
    {
        return balance;
    }

    void deposit(double amount)
    {
        if(amount>0)
        {
            balance+=amount;
            System.out.println("Amount Deposited Successfully");
        }
        else
        {
            System.out.println("Invaid Amount. Check it");
        }
    }
    void withdraw(double amount)
    {
        if(amount>0 && balance>=amount)
        {
            balance-=amount;
            System.out.println("Amount Withdrawn Successfully");
        }
        else
        {
            System.out.println("Invalid Amount or Insufficient Balance. Check it");
        }
        
    }
}

public class Bank{
    public static void main(String[] args)
    {
        Scanner ob=new Scanner(System.in);
        System.out.println("Enter Account Number:");
        int acc_no=ob.nextInt();
        ob.nextLine();
        System.out.println("Enter Account Holder Name:");
        String name=ob.nextLine();

        Account ac=new Account(acc_no,name);

        while(true)
        {
            System.out.println("Banking System");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Exit");
            int choice=ob.nextInt();
            switch(choice)
            {
                case 1:
                    System.out.println("Available Balance:"+ ac.getBalance());
                    break;
                case 2:
                    System.out.println("Enter Deposit Amount:");
                    double deposit_amt=ob.nextDouble();
                    ac.deposit(deposit_amt);
                    System.out.println("Available Balance:"+ac.getBalance());
                    break;
                case 3:
                    System.out.println("Enter Withdraw Amount:");
                    double withdraw_amt=ob.nextDouble();
                    ac.withdraw(withdraw_amt);
                    System.out.println("Available Balance:"+ac.getBalance());
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                    ob.close();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }


    }
}