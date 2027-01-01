public class HouseHold implements Inspectable {
    private static final int Inspection_Interval_Days = 90;

    private final String houseHoldId;
    private final String headOfFamily;
    private final String address;
    private boolean hasCleanWater;

    public HouseHold(String houseHoldId, String headOfFamily, String address, boolean hasCleanWater) {
        if (houseHoldId == null || houseHoldId.isBlank()) {
            throw new IllegalArgumentException("Household ID cannot be empty.");
        }
        if (headOfFamily == null || headOfFamily.isBlank()) {
            throw new IllegalArgumentException("Head of family name cannot be empty.");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        this.houseHoldId = houseHoldId.trim();
        this.headOfFamily = headOfFamily.trim();
        this.address = address.trim();
        this.hasCleanWater = hasCleanWater;
    }

    public String getHouseHoldId() {
        return houseHoldId;
    }
    public String getHeadOfFamily() {
        return headOfFamily;
    }
    public String getAddress() {
        return address;
    }
    public boolean HasCleanWater() {
        return hasCleanWater;
    }
    public void setWaterAccess(boolean hasCleanWater) {
        this.hasCleanWater = hasCleanWater;
    }

    @Override
    public String getInspectionSummary() {
        String waterStatus = hasCleanWater ? "Clean Water Available" : "No Clean water";
        return "Household [" + houseHoldId + "] " + headOfFamily + " (" + address + ") - " + waterStatus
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
