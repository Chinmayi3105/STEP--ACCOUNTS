//Chinmayi Vinay(RA2511056010156)-Done
//Mahi Jain(RA2511056010130)-Done
//Shreya Das(RA2511056010127)-Done

public class Main {

    static class BankAccount {
        String owner, type;
        int balance;

        BankAccount(String o, int b, String t) {
            owner = o; balance = b; type = t;
        }
    }

    static class AccountSetup {
        BankAccount account;
        AccountSetup(String o, int b, String t) {
            account = new BankAccount(o, b, t);
        }
    }

    static class AccountViewer {
        BankAccount a;
        AccountViewer(BankAccount a) { this.a = a; }
        void display() {
            System.out.println(a.owner + " " + a.balance + " " + a.type);
        }
    }

    static class DepositTracker {
        int getTotalDeposits(int[] d) {
            int sum = 0;
            for (int i = 0; i < d.length; i++) sum += d[i];
            return sum;
        }
    }

    static class OverdraftChecker {
        boolean allSufficient(int[] w, int min) {
            for (int i = 0; i < w.length; i++)
                if (w[i] > min) return false;
            return true;
        }
    }

    static class AccountTypeDesk {
        void checkType(String type, String[] allowed) {
            for (int i = 0; i < allowed.length; i++)
                if (type.equals(allowed[i])) {
                    System.out.println("Access granted");
                    return;
                }
            System.out.println("Not supported");
        }
    }

    static class BankSummary {
        void printSummary(String owner, int total, boolean ok) {
            System.out.println(owner + " " + total + " " + ok);
        }
    }

    public static void main(String[] args) {

        int[] deposits = {200, 500, 150};
        String[] types = {"Savings", "Fixed"};

        AccountSetup a = new AccountSetup("Alice", 5000, "Savings");

        new AccountViewer(a.account).display();

        int total = new DepositTracker().getTotalDeposits(deposits);

        boolean ok = new OverdraftChecker().allSufficient(deposits, 100);

        new AccountTypeDesk().checkType(a.account.type, types);

        new BankSummary().printSummary(a.account.owner, total, ok);
    }
}
