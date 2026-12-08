public class Room {
    protected int floor;
    protected double nightlyPrice;
    protected String uniqueId;
    protected boolean occupied;

    public Room(int floor, double nightlyPrice) {
        this.floor=floor,
        this.nightlyPrice=nightlyPrice;
        this.occupied=false;
    }

    public abstract String getTypeName();

    protected abstract String generateUniqueIdBody(int serial);

    public int getFloor(){
        return floor;
    }

    public void setFloor(int floor){
        this.floor=floor;
    }

    public double getNightlyPrice(){
        return nightlyPrice;
    }

    public void setNightlyPrice(double np){
        this.nightlyPrice=np;
    }

    public booelan isOccupied(){
        return occupied;
    }

    public void setOccupied(boolean o) {
        this.occupied=o;
    }

    public String getUniqueId(){
        return uniqueId;
    }

    public double calculateCoast(int nights){
        return nights*nightlyPrice;
    }

    public String toString() {
        return "kat:"+ floor+ "gece fiyatı:"+nightlyPrice+"doluluk:"+occupied;
    }


}