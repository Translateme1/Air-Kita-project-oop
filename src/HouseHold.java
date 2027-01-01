public class HouseHold implements Inspectable {
    private static final int Inspection_Interval_Days = 90;

    private final String HouseHoldId;
    private final String HeadOfFamily;
    private final String address;
    private boolean HasCleanWater;

    public HouseHold(String HouseHoldId, String HeadOfFamily, String address, boolean HasCleanWater) {
        if (HouseHoldId == null || HouseHoldId.isBlank()) {
            throw new IllegalArgumentException("Household ID cannot be empty.");
        }
        if (HeadOfFamily == null || HeadOfFamily.isBlank()) {
            throw new IllegalArgumentException("Head of family name cannot be empty.");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        this.HouseHoldId = HouseHoldId.trim();
        this.HeadOfFamily = HeadOfFamily.trim();
        this.address = address.trim();
        this.HasCleanWater = HasCleanWater;
    }

    public String getHouseHoldId() {
        return HouseHoldId;
    }
    public String getHeadOfFamily() {
        return HeadOfFamily;
    }
    public String getAddress() {
        return address;
    }
    public boolean HasCleanWater() {
        return HasCleanWater;
    }
    public void setWaterAccess(boolean HasCleanWater) {
        this.HasCleanWater = HasCleanWater;
    }

    @Override
    public String getInspectionSummary() {
        String WaterStatus = HasCleanWater ? "Clean Water Available" : "No Clean water";
        return "Household [" + HouseHoldId + "] " + HeadOfFamily + " (" + address + ") - " + WaterStatus
                + " | Inspect every  " + Inspection_Interval_Days + " days";
    }

    @Override
    public boolean isInspectionDue(int daysSinceLast) {
        if (daysSinceLast < 0) {
            throw new IllegalArgumentException("Days since last cannot be negative.");
        }
        return daysSinceLast >= Inspection_Interval_Days;
    }
}
