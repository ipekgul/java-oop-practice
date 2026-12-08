public final class Suite extends Room {
    private String viewType;

        public Suite(int floor,double nightlyPrice,String viewType,int serial){
        super(floor,nightlyPrice);
        this.viewType=viewType;
        this.serial=serial;

    }
    @Override
    protected String getUniqueIdBody(int serial){
        return "Suite:"+serial;
    }

    @Override
    public String getTypeName(){
        return "Suite";
    }

    public String getViewType(){
        return viewType;
    }

    public void setViewType(){
        this.viewType=viewType;
    }


}