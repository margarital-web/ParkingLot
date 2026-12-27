public class Main{
    public static void main( String[] args) {
        ParkingSpot spot5 = new ParkingSpot("VIP", 1000, false);
        spot5.occupy();

        System.out.println("Is occupied: " + spot5.isOccupied());
        ParkingSpot spot6 = new ParkingSpot("Regular", 500, false);
        double total = spot6.calculatePrice(3);

        System.out.println("Total price: " + total);
        System.out.println("ID: " + spot6.getId());
        System.out.println("Type: "+ spot6.getSpotType());
        System.out.println("Price per hour: "+ spot6.getPricePerHour());
        spot6.setSpotType("VIP");
        spot6.setPricePerHour(1200);
        spot6.setOccupied(true);
        System.out.println("Updated spot: "+ spot6);
        try{
            spot6.setPricePerHour(-100);
        } catch(IllegalArgumentException e){
            System.out.println("Invalid price: " + e.getMessage());
        }
        spot6.vacate();
        System.out.println("After vacating: " + spot6.isOccupied());
        ParkingLot lot= new ParkingLot(3);
        ParkingSpot spot7= new ParkingSpot("Regular",500,false);
        ParkingSpot spot8= new ParkingSpot("VIP", 1000,true);
        ParkingSpot spot9= new ParkingSpot("Regular",700,false);
        lot.addSpot(spot7);
        lot.addSpot(spot8);
        lot.addSpot(spot9);
        ParkingSpot found= lot.findSpot(spot7.getId());
        System.out.println(found);
        boolean removed=lot.removeSpot(spot7.getId());
        System.out.println("Removed: "+ removed);
        System.out.println("After removal: " + lot.findSpot(spot7.getId()));
        System.out.println("Free spots: "+ lot.countFreeSpots());
        System.out.println("Occupied spots: " + lot.countOccupiedSpots());
        }
    }