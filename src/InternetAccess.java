public class InternetAccess implements Accessible {
    private final String stationId;
    private boolean inUse = false;

    public InternetAccess(String stationId) { this.stationId = stationId; }

    @Override public String getTitle() { return "Internet Station " + stationId; }
    @Override public String getResourceType() { return "Internet Access"; }

    @Override
    public void access() {
        if (inUse) throw new IllegalStateException(getTitle() + " is currently in use.");
        inUse = true;
        System.out.println("[Internet] Accessing: " + getTitle());
    }

    @Override
    public void release() {
        inUse = false;
        System.out.println("[Internet] Released: " + getTitle());
    }
}