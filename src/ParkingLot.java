public class ParkingLot {
    private ParkingSpot[] spots; //stores parking spots
    private final int capacity;
    private int size=0;
    public ParkingLot(int capacity){
        if(capacity<=0){
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity=capacity;
        this.spots= new ParkingSpot[capacity];
    }
    public void addSpot(ParkingSpot spot){
        if (spot == null) {
            throw new IllegalArgumentException("Spot cannot be null");
        }
        if (size==capacity){
            throw new IllegalStateException("Parking lot is full");
        }
        spots[size]=spot;
        size++;
    }
    public ParkingSpot findSpot(int id){
        for (int i=0;i<size;i++){
            if (spots[i].getId()==id){
                return spots[i];
            }
        }
        return null;
    }
    public boolean removeSpot(int id){
        for (int i=0;i<size;i++){
            if(spots[i].getId()==id){
                for (int j=i; j<size-1;j++){
                    spots[j] = spots[j+1];
                }
                size--;
                spots[size]=null;
                return true;
            }
        }
        return false;
    }
    public int countFreeSpots(){
        int count=0;
        for (int i=0; i<size;i++){
            if(!spots[i].isOccupied()){
                count++;
            }
        }
        return count;
    }
    public int countOccupiedSpots(){
        int count=0;
        for (int i=0; i<size;i++){
            if (spots[i].isOccupied()){
                count++;
            }
        }
        return count;
    }
}
