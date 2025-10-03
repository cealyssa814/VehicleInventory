public class Vehicle {
    private long vehicleId;         // e.g., 101121
    private String makeModel;       // e.g., "Ford Explorer"
    private String color;           // e.g., "Red"
    private int odometerReading;    // e.g., 45000
    private float price;            // e.g., 13500.00f

    public Vehicle(long vehicleId, String makeModel, String color, int odometerReading, float price) {
        this.vehicleId = vehicleId;
        this.makeModel = makeModel;
        this.color = color;
        this.odometerReading = odometerReading;
        this.price = price;
    }

    public long getVehicleId() { return vehicleId; }
    public void setVehicleId(long vehicleId) { this.vehicleId = vehicleId; }

    public String getMakeModel() { return makeModel; }
    public void setMakeModel(String makeModel) { this.makeModel = makeModel; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getOdometerReading() { return odometerReading; }
    public void setOdometerReading(int odometerReading) { this.odometerReading = odometerReading; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | %-18s | Color: %-8s | Odometer: %6d | $%.2f",
                vehicleId, makeModel, color, odometerReading, price
        );
    }
}
