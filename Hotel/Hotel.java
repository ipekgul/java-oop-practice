import java.util.ArrayList;
import java.util.LinkedList;


public class Hotel {
    private int capacity;
    private int serialCounter;
    private ArrayList<Room> rooms;
    private LinkedList<String> history;

    public Hotel(int capacity) {
        this.capacity=capacity;
        this.rooms = new ArrayList<>();
        this.history = new LinkedList<>();
        int serialCounter=500;
    }

    public int getCapacity() {
        return caapcity;
    }

    public void setCapacity(int c){
        this.capacity=c;
    }

    public void addRoom(Room room){
        if(rooms.size()<capacity) {
            rooms.add(room);
        }

    }

    public StandardRoom creatStandardRoom(int floor,double nightlyPrice,int bedCount){
        StandardRoom room= new StandardRoom(floor,nightlyPrice,bedCount);
        serialCounter++;
        return room;
    }

    public Suite createSuite(int floor,double nightlyPrice,String viewType){
        Suite room=new Suite(floor,nightlyPrice,viewType);
        serialCounter++;
        return room;
    }

    public void printAllRooms(){
        for(Room r:rooms){
            System.out.println(r);
        }
    }

    public Room findById(String id){
        for(Room r:rooms){
            if(r.getUniqueId().equals(id)){
                return r;
            }
        }
    }

    public void checkIn(String id){
        if(!rooms.findById(id).isOccupied()){
            //şuan uygun 
           rooms.findById(id).isOccupied()=false;
           rooms.addFirst(rooms.findById(id));
        }
    }

    public void checkOut(String id,int nights){
        if(rooms.findById(id).isOccupied()){
            Room r=rooms.findById(id);
            r.calculateCoast(nights);
            r.setOccupied(false);
        }
    }

    public void printHistory(){
        for(String room : history){

        System.out.println(room.data);
        }
    }
}