import java.util.Scanner;
class InsufficientBalanceException extends Exception { 
InsufficientBalanceException(String msg) {
super(msg);
}
}
class BankAccount { 
int balance = 10000;
void withdraw(int amount) throws InsufficientBalanceException { 
if (amount > balance) {
throw new InsufficientBalanceException("Insufficient 
Balance!");
}
balance -= amount; 
System.out.println("Withdrawn: " + amount);
System.out.println("Remaining Balance: " + balance);
}
}
public class Main {
public static void main(String[] args) {
Scanner s = new Scanner(System.in); 
BankAccount b = new BankAccount();
System.out.println("Current Balance: 10000"); 
System.out.print("Enter amount to withdraw: "); 
int amount = s.nextInt();
try {
b.withdraw(amount);
}
catch (InsufficientBalanceException e) { 
System.out.println("Exception: " + e.getMessage());
}
finally {
System.out.println("Transaction Attempted");
}
s.close();
}
}