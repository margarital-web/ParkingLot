public class ParkingTest {
    public static void main(String[] args){
        ParkingSpot spot=new ParkingSpot("Regular",500,false);
        if (spot.getPricePerHour()==500){
            System.out.println("Test 1: PASS");
        } else{
            System.out.println("Test 1: FAIL");
        }
        spot.occupy();
        if (spot.isOccupied()){
            System.out.println("Test 2: PASS");
        } else{
            System.out.println("Test 2: FAIL");
    }
        spot.vacate();
        if (!spot.isOccupied()){
            System.out.println("Test 3: PASS");
        } else{
            System.out.println("Test 3: FAIL");
        }
        if (spot.calculatePrice(3)== 1500){
            System.out.println("Test 4: PASS");
        } else{
            System.out.println("Test 4: FAIL");
        }
        try{
            spot.setPricePerHour(-500);
            System.out.println("Test 5:FAIL");
        } catch(IllegalArgumentException e ){
            System.out.println("Test 5: PASS");
        }
        ParkingLot lot=new ParkingLot(2);
        lot.addSpot(spot);
        if (lot.findSpot(spot.getId())==spot){
            System.out.println("Test 6: PASS");
        } else{
            System.out.println("Test 6: FAIL");
        }
        lot.removeSpot(spot.getId());
        if (lot.findSpot(spot.getId())== null){
            System.out.println("Test 7: PASS");
        } else{
            System.out.println("Test 7: FAIL");
        }
        ParkingLot smallLot = new ParkingLot(1);
        ParkingSpot first= new ParkingSpot("Regular",500, false);
        ParkingSpot second= new ParkingSpot("VIP",1000,false);
        smallLot.addSpot(first);
        try{
            smallLot.addSpot(second);
            System.out.println("Test 8: FAIL");
        } catch(IllegalStateException e){
            System.out.println("Test 8: PASS");
        }
        }
}
