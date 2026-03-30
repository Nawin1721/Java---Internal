class BankAccountEX {
    int AccNum;
    double Bal;

    void AccDetails(int AccNum, double Bal) {
        this.AccNum = AccNum;
        this.Bal = Bal;
    }

    void Display() {
        System.out.println("Account Number : " + AccNum);
        System.out.println("Balance : " + Bal);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        BankAccountEX myobj = new BankAccountEX();
        myobj.AccDetails(12345, 5555.69);
        myobj.Display();
    }
}