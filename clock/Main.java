public class Main {
    public static void main(String[] args) throws InterruptedException {
        ClockDisplay clock = new ClockDisplay();

        while (true) {
            clock.setToCurrentTime(); // refresh ke waktu sekarang
            System.out.println(clock.getTime());
            Thread.sleep(1000); // update tiap 1 detik
        }
    }
}
