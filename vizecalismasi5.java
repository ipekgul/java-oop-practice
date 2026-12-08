
public class Cinema {

    private double balance;
    private int ticketCount;
    private double ticketPrice;


    public Cinema(double ticketPrice, int ticketCount) {
        this.ticketPrice = ticketPrice;
        this.ticketCount = ticketCount;
        this.balance = 0.0;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getTicketcount() {
        return ticketCount;
    }


    public double getBalance() {
        return balance;
    }

    public boolean addMoney(double amount) {

        if(amount==10.0|| amount==20.0||amount==50.0||amount==100.0) {
            balance+=amount;
            return true;
        }
        else return false;

    }


    public int buyTickets() {
        int myTicketCount=0;
        
        if(getBalance()/getTicketPrice()>1 && getBalance()/getTicketPrice()<getTicketCount()) {
            myTicketCount=getBalance()/getTicketPrice();
    }

        if(getBalance()/getTicketPrice()>getTicketCount()) {
            // yeterli bilet yok
            myTicketCount=getTicketCount();
        }
        if(getBalance()/getTicketPrice()<1){
            // yeterli para yok bilet almaya
            return 0;
        }

        return myTicketCount;

}
}