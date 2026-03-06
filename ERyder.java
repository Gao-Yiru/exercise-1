public class ERyder {
    private String bikeID;
    private int batteryLevel;
    private boolean isAvailable;
    private double kmDriven;

    public ERyder() {
        this.bikeID = "NoID";
        this.batteryLevel = 0;
        this.isAvailable = false;
        this.kmDriven = 0.0;
    }
    



    public ERyder(String bikeID, int batteryLevel, boolean isAvailable, double kmDriven) {
    this.bikeID = bikeID;
    this.setBatterylevel(batteryLevel);
    this.isAvailable = isAvailable;
    this.kmDriven = kmDriven;
}

    public void ride() {
    if (this.batteryLevel > 0 && this.isAvailable) {
        System.out.println("The bike is available.");
    } else {
        System.out.println("The bike is not available.");
    }
        
    } 


    public void printBikeDetails() {
        System.out.println("===== Bike Details =====");
        System.out.println("Bike ID: " + this.bikeID);
        System.out.println("Battery Level: " + this.batteryLevel + "%");
        System.out.println("Is Available: " + this.isAvailable);
        System.out.println("Total KM Driven: " + this.kmDriven + " km");
        System.out.println("========================");
        System.out.println();
    }


    public String getBikeID() {
        return bikeID;
    }   
    public void setBikeID(String bikeID) {
        this.bikeID = bikeID;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
    public void setBatterylevel(int batteryLevel) {
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            this.batteryLevel = 0;
        }
    }



    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }   

    public double getKmDriven() {
        return kmDriven;
    }
    public void setKmDriven(double kmDriven) {
        this.kmDriven = kmDriven;
    }   
}




