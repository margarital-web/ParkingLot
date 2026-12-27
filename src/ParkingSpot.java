public class ParkingSpot {
    private static  int nextId=1; // unique id
    private final int id;
    private String spotType;
    private double pricePerHour;
    private boolean occupied;
    public ParkingSpot(String spotType,double pricePerHour){  //constructor default occupied status

        this(spotType,pricePerHour,false);
    }
    public ParkingSpot(String spotType, double pricePerHour, boolean occupied){
        if (spotType==null || spotType.isBlank()){
            throw new IllegalArgumentException("Spot type cannot be empty");
        }
        if (pricePerHour<=0){
            throw new IllegalArgumentException("Price must be positive number");
        }
        this.id=nextId++;
        this.spotType = spotType;
        this.pricePerHour= pricePerHour;
        this.occupied= occupied;
    }
    public int getId(){

        return id;
    }
    public String getSpotType(){

        return spotType;
    }
    public double getPricePerHour() {
        return pricePerHour;
    }
    public boolean isOccupied(){

        return occupied;
    }
    public void setOccupied(boolean occupied){
        this.occupied=occupied;
    }
    public void setPricePerHour(double pricePerHour) {
        if (pricePerHour <= 0) {
            throw new IllegalArgumentException("Price must be positive number");
        }
        this.pricePerHour=pricePerHour;
    }
    public void setSpotType(String spotType){
        if (spotType == null || spotType.isBlank()) {
            throw new IllegalArgumentException("Spot type cannot be empty");
        }
        this.spotType=spotType;
    }
    public void occupy(){
        if(occupied){
            throw new IllegalStateException("Parking spot is already occupied");
        }
        occupied=true;
    }
    public void vacate(){ //makes parking spot free
        if(!occupied){
            throw new IllegalStateException("Parking spot is already vacant");
        }
        occupied=false;
    }
    public double calculatePrice(int hours){
        if(hours<=0){
            throw new IllegalArgumentException("Hours must be positive");
        }
        return pricePerHour * hours;
    }
@Override
    public String toString(){
        return "ParkingSpot{"+
                "id = "+ id+
                ", spotType='" + spotType+'\'' +
                ", pricePerHour=" + pricePerHour +
                ", occupied=" + occupied +
                '}';

}
}
