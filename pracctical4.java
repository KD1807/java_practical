import java.util.Scanner;

class InsufficientBalanceException extends Exception { public InsufficientBalanceException(String msg) {
super(msg);
}
}

class Account {
private int accountNumber; private String name; private double balance;
private static int count; static {
count = 0;
System.out.println("ATM System Initialized");
}

public Account(int accountNumber, String name, double balance) { this.accountNumber = accountNumber;
this.name = name; this.balance = balance;
}

public void deposit(double amount) { if (amount <= 0)
throw new IllegalArgumentException("Invalid amount");

balance += amount; count++;
System.out.println("Amount deposited successfully");
}
 
public void withdraw(double amount) throws InsufficientBalanceException {
if (amount <= 0)
throw new IllegalArgumentException("Invalid amount");

if (amount > balance)
throw new InsufficientBalanceException("Insufficient balance");

balance -= amount; count++;
System.out.println("Withdrawal successful");
}

public void checkBalance() { System.out.println("Balance: Rs. " + balance); count++;
}

public static void displayCount() { System.out.println("Total transactions: " + count);
}
}

public class Practical4 {
public static void main(String[] args) { Scanner sc = new Scanner(System.in);
Account a = new Account(101, "Rahul", 5000); int choice = 0;

do {
System.out.println("\n1. Deposit"); System.out.println("2. Withdraw"); System.out.println("3. Check Balance"); System.out.println("4. Transaction Count"); System.out.println("5. Exit"); System.out.print("Enter choice: ");

try {
choice = sc.nextInt();

switch (choice) { case 1:
System.out.print("Enter amount: "); a.deposit(sc.nextDouble());
break;

case 2:
System.out.print("Enter amount: ");
 
a.withdraw(sc.nextDouble()); break;

case 3:
a.checkBalance(); break;

case 4:
Account.displayCount(); break;

case 5:
System.out.println("Thank you!"); break;

default:
System.out.println("Invalid choice");
}
} catch (InsufficientBalanceException e) { System.out.println(e.getMessage());
} catch (IllegalArgumentException e) { System.out.println(e.getMessage());
} catch (java.util.InputMismatchException e) { System.out.println("Enter valid input"); sc.nextLine();
choice = 0;
}
} while (choice != 5);

sc.close();
}
}
