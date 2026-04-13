// Aadish jain RA2511056010151 Present
// Richa Yadavv RA2511056010158 Present 
// Timothy Ganaseelam RA2511056010087 Absent 


class BankAccount {
    String owner;
    int balance;
    String type;

    public BankAccount(String owner, int balance, String type) {
        this.owner = owner;
        this.balance = balance;
        this.type = type;
    }
}

// C1
class AccountSetup {
    BankAccount account;

    public AccountSetup(String owner, int balance, String type) {
        this.account = new BankAccount(owner, balance, type);
    }
}

// C2
class AccountViewer {
    BankAccount account;

    public AccountViewer(BankAccount account) {
        this.account = account;
    }

    public void display() {
        System.out.println("Owner: " + account.owner +
                           ", Balance: " + account.balance +
                           ", Type: " + account.type);
    }
}

// C3
class DepositTracker {
    BankAccount account;

    public DepositTracker(BankAccount account) {
        this.account = account;
    }

    public int getTotalDeposits(int[] deposits) {
        int total = 0;
        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }
        return total;
    }
}

// C4
class OverdraftChecker {
    BankAccount account;

    public OverdraftChecker(BankAccount account) {
        this.account = account;
    }

    public boolean allSufficient(int[] withdrawals, int minBalance) {
        for (int i = 0; i < withdrawals.length; i++) {
            if (withdrawals[i] > minBalance) {
                return false;
            }
        }
        return true;
    }
}

// MAIN
public class Main {
    public static void main(String[] args) {

        int[] deposits = {200, 500, 150};

        AccountSetup a = new AccountSetup("Alice", 5000, "Savings");

        AccountViewer av = new AccountViewer(a.account);
        av.display();

        DepositTracker dt = new DepositTracker(a.account);
        int total = dt.getTotalDeposits(deposits);
        System.out.println("Total Deposits: " + total);

        OverdraftChecker oc = new OverdraftChecker(a.account);
        boolean ok = oc.allSufficient(deposits, 100);
        System.out.println("All withdrawals sufficient: " + ok);
    }
}
