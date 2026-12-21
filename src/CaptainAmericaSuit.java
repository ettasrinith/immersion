class CaptainAmericaSuit {
    String suitName;
    int shieldStrength;
    boolean missionReady;

    CaptainAmericaSuit (String suitName, int shieldStrength, boolean missionReady) {
        this.suitName = suitName;
        this.shieldStrength = shieldStrength;
        this.missionReady = missionReady;
    }

    CaptainAmericaSuit (String suitName, int shieldStrength) {
        this.suitName = suitName;
        this.shieldStrength = shieldStrength;
    }

    CaptainAmericaSuit (String suitName) {
        this(suitName, 80);
    }

    void throwShield() {
        if (missionReady == true) {
            System.out.println(suitName + " shield strength is " + shieldStrength + ". ready for mission!");
        } else {
            System.out.println(suitName + " is not ready. shield needs repair.");
        }
    }
}
