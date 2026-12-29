public enum AssetStatus {
    WORKING("Working"),
    DAMAGED("Damaged"),
    UNDER_REPAIR("Under Repair");

    private final String label;

    private AssetStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean isWaterFlowing() {
        return this == WORKING;
    }
}