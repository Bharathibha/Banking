package DemoProjects;

import java.util.Scanner;

class UserDetails{
	private String name;
    private int accountNumber;
    private long mobile;
    private String branch;
    private double balance;

    public UserDetails(String name, int accountNumber, long mobile, String branch, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.mobile = mobile;
        this.branch = branch;
        this.balance = balance;
    }
    public String getName() {
    	return name; 
    	}
    public int getAccountNumber() {
    	return accountNumber; 
    	}
    public long getMobile() {
    	return mobile;
    	}
    public String getBranch() {
    	return branch; 
    	}
    public double getBalance() {
    	return balance;
    	}

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance =balance -  amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Your New Balance is" + balance );
            
        } 
         if(balance<=500){
        	System.out.println("ALERT: Minimum balance of 500 should be maintained");
        }
         if(balance ==0) {
        	 System.out.println("WARNING: Your account balance is 0");
         }
        else {
            System.out.println("Insufficient balance!");
        }
    }
    
    
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }


}
public class BankAccount {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        // Existing users
        UserDetails[] users = new UserDetails[100]; // allow up to 100 users
        users[0] = new UserDetails("Arun", 10201, 9876543210L, "Branch1", 1000.0);
        users[1] = new UserDetails("Varun", 10202, 8765432109L, "Branch2", 2000.0);
        users[2] = new UserDetails("Meera", 10203, 7654321098L, "Branch3", 3000.0);
        users[3] = new UserDetails("Bobby", 10204, 6543210987L, "Branch4", 4000.0);
        users[4] = new UserDetails("Deni", 10205, 5432109876L, "Branch5", 5000.0);

        int userCount = 5; // number of existing users
       // next account number for new users
       // int nextAccountNumber = users[userCount-1].getAccountNumber(); 
        int nextAccountNumber=10206;

        UserDetails currentUser = null;
        
        while(true) {
        	System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Create Account");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            
            switch(choice) {
            case 1: 
                System.out.print("Enter your account number: ");
                int depAccNo = sc.nextInt();
                sc.nextLine();

                currentUser = null;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].getAccountNumber() == depAccNo) {
                        currentUser = users[i];
                        break;
                    }
                }

                if (currentUser != null) {
                    System.out.print("Enter amount to deposit: ");
                    double da = sc.nextDouble();
                    currentUser.deposit(da);;
                } else {
                    System.out.println("Account not found!");
                }
                break;
                
            case 2: 
                System.out.print("Enter your account number: ");
                int witAccNo = sc.nextInt();
                sc.nextLine();

                currentUser = null;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].getAccountNumber() == witAccNo) {
                        currentUser = users[i];
                        break;
                    }
                }

                if (currentUser != null) {
                    System.out.print("Enter amount to withdraw: ");
                    double wa = sc.nextDouble();
                    currentUser.withdraw(wa);;
                } else {
                    System.out.println("Account not found!");
                }
                break;
                
            case 3: 
                System.out.print("Enter your account number: ");
                int balAccNo = sc.nextInt();
                sc.nextLine();

                currentUser = null;
                for (int i = 0; i < userCount; i++) {
                    if (users[i].getAccountNumber() == balAccNo) {
                        currentUser = users[i];
                        break;
                    }
                }

                if (currentUser != null) {
                    currentUser.checkBalance();
                } else {
                    System.out.println("Account not found!");
                }
                break;

            case 4: 
                System.out.print("Enter your name: ");
                String name = sc.nextLine();
                System.out.print("Enter your branch: ");
                String branch = sc.nextLine();
                System.out.print("Enter your mobile number: ");
                long mobile = sc.nextLong();
                sc.nextLine();

                users[userCount] = new UserDetails(name, nextAccountNumber, mobile, branch, 0.0);
                System.out.println("Account created successfully! Your account number is: " + nextAccountNumber);
                userCount++;
                nextAccountNumber++;
                break;

            case 5:
                System.out.println("Thank you! Exiting...");
                sc.close();
                return;

            default:
                System.out.println("Invalid choice");
            }

        }



	}

}
