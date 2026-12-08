public abstract class Room {

    protected int roomNumber;
    protected double nightlyPrice;
    protected boolean occupied;

    public Room(int roomNumber, double nightlyPrice) {
        this.roomNumber = roomNumber;
        this.nightlyPrice = nightlyPrice;
        this.occupied = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getNightlyPrice() {
        return nightlyPrice;
    }

    public void setNightlyPrice(double nightlyPrice) {
        this.nightlyPrice = nightlyPrice;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    // SORU 1
    public boolean checkIn() {
        if( ocuupied==false ) {
            this.occupied=true;
            return ocuupied;
        }

        if(occupied==true) {
            return false;
        }

    }

    // SORU 2
    public void checkOut() {
        if(occupied==true) {
            this.occupied=false;
        }
        
    }

    public abstract double calculateCost(int nights);
}

//2. kısım

public class DeluxeRoom extends Room implements Discountable {

    private double serviceFee;

    public DeluxeRoom(int roomNumber,
                      double nightlyPrice,
                      double serviceFee) {

        super(roomNumber, nightlyPrice);
        this.serviceFee = serviceFee;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(double serviceFee) {
        this.serviceFee = serviceFee;
    }

    // SORU 4
    @Override
    public double calculateCost(int nights) {
        this.serviceFee=nightlyprice*nights;
        return serviceFee;

    }

    // SORU 5
    @Override
    public double applyDiscount(double price) {
        double tmp= (price*9)/10;
        return tmp;

    }
}

//3. kısım

import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;

    public Hotel() {
        rooms = new ArrayList<>();
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    // SORU 6
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // SORU 7
    public Room findRoom(int number) {
        for(int i=0;i<rooms.size();i++) {
            if(rooms.get(i).getRoomNumber()==number){
                return rooms.get(i);
            }
        }
        return null;

    }

    // SORU 8
    public int countAvailableRooms() {
        int count=0;
        for(int i=0;i<rooms.size();i++) {
            if(rooms.get(i).isOccupied()==false) {
                count++;
            }
        }
        return count;
    }

    // SORU 9
    public double calculateTotalRevenue(int nights) {
        for(int i=0;i<rooms.size();i++) {
            double totalFee==0;
            if(rooms.get(i).occupied==true) {
                totalFee+=rooms.get(i).calculateCoast(nights);
            }
        }
        return totalFee;

    }


    public Room findMostExpensiveRoom() {

        if(rooms.isEmpty()){
            return null;
        }

        double mostPrice=rooms.get(0).getNightlyPrice();
        Room tmp=rooms.get(0);
        for(Room r : rooms) {
            if(r.getNightlyPrice()>mostPrice){
                tmp=r;
                mostPrice = r.getNightlyPrice();
            }
        }
        return tmp;
    }


    public Room findCheapestAvailableRoom() {
        Room tmp=null;

        if(rooms.isEmpty()) {
            return null;
        }

        for(Room r: rooms) {
            if(r.isOccupied()==false) {
            
                if(tmp==null || r.getNightlyPrice()<tmp.getNightlyPrice()) {
                    tmp=r;
                }
            }
        }
        return tmp;
}

public Room findMostExpensiveOccupiedRoom() {
    Room tmp=null;
    for(Room r:rooms) {
        if(r.isOccupied()) {
            if(tmp==null|| r.getNightlyPrice()>tmp.getNightlyPrice()) {
                tmp=r;
            }
        }
}
return tmp;

}

}