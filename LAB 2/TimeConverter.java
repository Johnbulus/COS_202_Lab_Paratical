//NAME: BULUS JOHN 
// MATRIC NO: CIS/CSC/24/093//

public class TimeConverter {
    public static void main(String[] args) {
        int totalSeconds = 10000;

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println(hours + " hours, " + minutes + " minutes, and " + seconds + " seconds");
    }
}