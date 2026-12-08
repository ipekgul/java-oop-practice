public class StandardRoom extends Room{
    private int bedCount;

    public StandardRoom(int floor,int bedCount,double nightlyPrice,int serial){
        super(floor,nightlyPrice);
        this.bedCount=bedCount;
        this.uniqueId = generateUniqueIdBody(serial);
    }

    @Override

    protected String generateUniqueIdBody(int serial) {
        return "STD"+serial;
    }

    @Override

    public String getTypeName(){
        return "Standard";
    }

    public int getBedCount(){
        return bedCount;
    }

    public void setBedCount(int bc){
        this.bedCount=bc;
    }



}