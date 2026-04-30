class CafeManager {
    private static CafeManager instance;

    private CafeManager() {}

    public static CafeManager getInstance() {
        if (instance == null) {
            instance = new CafeManager();
        }
        return instance;
    }

    public void manage() {
        System.out.println("Managing cafe operations");
    }
}