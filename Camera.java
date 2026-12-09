public class Camera extends Equipment implements Rentable {
private static final double DEPOSIT = 1000.00;

    public Camera(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }
    
    @Override
    public double getExtraCharge() {
        return DEPOSIT;
    }

    @Override
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge();
    }

    @Override
    public String getTypeName() { return "Camera"; }

    @Override
    public void rent(int days) {
        setStatus("Rented");
    }

    @Override
    public void returnItem() {
        setStatus("Available");
    }
}
