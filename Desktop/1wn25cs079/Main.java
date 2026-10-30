 
 interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return 20.0;
        } else {
            return 20.0 + ((parkingHours - 2) * 10.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours + " hrs");
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
        System.out.println("-----------------------------------");
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return 50.0; // Flat base rate for the first 2 hours
        } else {
            return 50.0 + ((parkingHours - 2) * 30.0);
        }
    } // <-- Added missing closing brace here

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours + " hrs");
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
        System.out.println("-----------------------------------");
    }
}

public class ParkingManagementSystem {
    public static void main(String[] args) {
        ParkingCharge parkingRef;

        parkingRef = new TwoWheeler("KA-01-AB-1234", 5);
        parkingRef.displayParkingDetails();

        parkingRef = new FourWheeler("KA-05-CD-5678", 4);
        parkingRef.displayParkingDetails();
    }
}
