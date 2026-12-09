public class PowerTool extends Equipment implements Rentable {

    private static final double DEPOSIT = 500.00;

    public PowerTool(String id, String name, double dailyRate) {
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
    public String getTypeName() { return "PowerTool"; }

    @Override
    public void rent(int days) {
        setStatus("Rented");
    }

    @Override
    public void returnItem() {
        setStatus("Available");
    }
}