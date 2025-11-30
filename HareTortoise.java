import java.util.Random;

public class TortoiseHareRace {

    public static void main(String[] args) throws InterruptedException {
        int tortoisePos = 1;
        int harePos = 1;

        Random rand = new Random();

        System.out.println("BANG !!!!!");
        System.out.println("AND THEY'RE OFF !!!!!");

        while (true) {

            // Move tortoise
            int t = rand.nextInt(10) + 1; // 1–10
            if (t >= 1 && t <= 5) {             // Fast plod 50%
                tortoisePos += 3;
            } else if (t == 6 || t == 7) {      // Slip 20%
                tortoisePos -= 6;
            } else {                             // Slow plod 30%
                tortoisePos += 1;
            }
            if (tortoisePos < 1) tortoisePos = 1;

            // Move hare
            int h = rand.nextInt(10) + 1;
            if (h >= 1 && h <= 2) {              // Sleep 20%
                // No movement
            } else if (h == 3 || h == 4) {       // Big hop 20%
                harePos += 9;
            } else if (h == 5) {                 // Big slip 10%
                harePos -= 12;
            } else if (h >= 6 && h <= 8) {       // Small hop 30%
                harePos += 1;
            } else {                             // Small slip 20%
                harePos -= 2;
            }
            if (harePos < 1) harePos = 1;

            // Display track
            displayTrack(tortoisePos, harePos);

            // Check for winner
            boolean tWin = tortoisePos >= 70;
            boolean hWin = harePos >= 70;

            if (tWin && hWin) {
                System.out.println("It's a tie.");
                break;
            } else if (tWin) {
                System.out.println("TORTOISE WINS!!! YAY!!!");
                break;
            } else if (hWin) {
                System.out.println("Hare wins. Yuch.");
                break;
            }

            Thread.sleep(300); // slow down printing
        }
    }

    // Prints track with T, H, or OUCH!!!
    public static void displayTrack(int tPos, int hPos) {
        char[] track = new char[70];
        for (int i = 0; i < 70; i++) {
            track[i] = ' ';
        }

        if (tPos == hPos) {
            // OUCH!!! text starting at that position
            String ouch = "OUCH!!!";
            int start = Math.min(tPos - 1, 69);

            for (int i = 0; i < ouch.length() && start + i < 70; i++) {
                track[start + i] = ouch.charAt(i);
            }

        } else {
            if (tPos >= 1 && tPos <= 70) {
                track[tPos - 1] = 'T';
            }
            if (hPos >= 1 && hPos <= 70) {
                track[hPos - 1] = 'H';
            }
        }

        System.out.println(new String(track));
    }
}
