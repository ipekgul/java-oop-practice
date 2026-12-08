public class Hotel{
    private int capacity;
    private int serialCounter;

}

public abstract class Room {
    protected int floor;
    protected double nightlyPrice;
    protected boolean occupied;
    protected String uniqueId;

    public Room(int floor,double nightlyPrice){
        this.floor=floor;
        this.nightlyPrice=nightlyPrice;
        this.occupied=false;
    }

    protected abstract String generateUniqueIdBody(int serial);

    public abstract String getTypeName();
    
    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor=floor;
    }

    public double getNightlyPrice() {
        return nightlyPrice;
    }

    public void setNightlyPrice(double nightlyPrice) {
        this.nightlyPrice=nightlyPrice;
    }

    public boolean isOcuupied() {
        return this.occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied=occupied;
    }

    public double calculateCost(int nights) {
        return nights*nightlyPrice;
    }
    public String toString(){
        return uniqueId+ "floor:"+floor;
    }
    
}