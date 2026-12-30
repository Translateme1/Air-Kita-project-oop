public interface Inspectable {
    String getInspectionSummary();

    boolean isInspectionDue(int daysSinceLast);
}
