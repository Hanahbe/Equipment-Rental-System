public class Camera extends Equipment {

    public Camera(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    @Override
    public double getExtraCharge() {
        return 300.00;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge();
    }
}