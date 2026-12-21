public class CaptainApp {
    public static void main(String[] args) {
        CaptainAmericaSuit cap1 = new CaptainAmericaSuit("stealth suit", 100, true);
        CaptainAmericaSuit cap2 = new CaptainAmericaSuit("classic suit", 90);
        CaptainAmericaSuit cap3 = new CaptainAmericaSuit("winter suit");

        cap1.throwShield();
        cap2.throwShield();
        cap3.throwShield();
    }
}
