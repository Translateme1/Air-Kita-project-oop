import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class WaterAsset {
    private static final int INITIAL_CAPACITY = 4;

    private final String assetId;
    private final String name;
    private AssetStatus status;

    private WaterAsset[] children;
    private int childCount;

    private HouseHold[] households;
    private int householdCount;

    public WaterAsset(String assetId, String name) {
        this(assetId, name, AssetStatus.WORKING);
    }

    public WaterAsset(String assetId, String name, AssetStatus status) {
        if (assetId == null || assetId.isBlank()) {
            throw new IllegalArgumentException("Asset ID cannot be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Asset name cannot be empty.");
        }
        if (status == null) {
            throw new IllegalArgumentException("Asset status cannot be null.");
        }

        this.assetId = assetId.trim();
        this.name = name.trim();
        this.status = status;
        this.children = new WaterAsset[INITIAL_CAPACITY];
        this.childCount = 0;
        this.households = new HouseHold[INITIAL_CAPACITY];
        this.householdCount = 0;

    }

    public String getAssetId() {
        return assetId;
    }
    public String getName() {
        return name;
    }
    public AssetStatus getStatus() {
        return status;
    }
    public int getChildCount() {
        return childCount;
    }
    public int getHouseholdCount() {
        return householdCount;
    }
    public WaterAsset[] getChildren() {
        WaterAsset[] copy = new WaterAsset[childCount];
        for (int i = 0; i < childCount; i++) {
            copy[i] = children[i];
        }
        return copy;
    }

    public HouseHold[] getHouseholds() {
        HouseHold[] copy = new HouseHold[householdCount];
        for (int i = 0; i < householdCount; i++) {
            copy[i] = households[i];
        }
        return copy;
    }

    public void addChildAsset(WaterAsset child) {
        if (child == null) {
            throw new IllegalArgumentException("Child asset cannot be null.");
        }
    }
}
