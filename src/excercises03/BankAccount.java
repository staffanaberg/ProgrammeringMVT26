
package excercises03;

public class BankAccount {

    //saldo på vårt konto
    //int balance
    private int balance;

    //saldo börjar på 0
    public BankAccount() {
        balance = 0;
    }

    //Utöka programmet så att man kan skriva ut saldot
    //Ska jag returnera något? Nej -> public void metodNamn() {}
    //metodNamn? något med print

    public void printBalance() {
        System.out.println("Ditt saldo är nu: " +balance);
    }

    //setWidth -> ändra på width till ett nytt värde
    //getWidth -> returnerar width

    //Utöka programmet så att man kan bestämma ett nytt värde för saldo (dvs. balance)
    //Ska jag returnera något? Nej -> public void metodNamn(parameter) {}
    //metodNamn: setBalance
    //vad ska metoden göra?
    //ta emot en parameter med ett nytt värde
    //balance = parameter

    public void setBalance(int balance) {
        this.balance = balance;
    }

}
