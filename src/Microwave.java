/*
 * Microwave.java
 * CSC272 - Simplified Microwave
 *
 * Simulates a microwave control panel with four buttons. Each button is
 * implemented as a method:
 *   1. addThirtySeconds() - increases the cooking time by 30 seconds
 *   2. togglePowerLevel()  - switches the power level between 1 and 2
 *   3. start()             - prints "Cooking for ... seconds at level ..."
 *   4. reset()             - clears the time and returns power to level 1
 */
public class Microwave {

    // ----- State of the control panel -----
    private int seconds;     // total cooking time set on the timer
    private int powerLevel;  // current power level: 1 or 2

    // When a microwave is first plugged in: no time set, lowest power level.
    public Microwave() {
        seconds = 0;
        powerLevel = 1;
    }

    // ----- Button 1: add 30 seconds to the timer -----
    public void addThirtySeconds() {
        seconds += 30;
        System.out.println("[+30s button] Time is now " + seconds + " seconds.");
    }

    // ----- Button 2: toggle power level between 1 and 2 -----
    public void togglePowerLevel() {
        if (powerLevel == 1) {
            powerLevel = 2;
        } else {
            powerLevel = 1;
        }
        System.out.println("[Power button] Power level switched to level " + powerLevel + ".");
    }

    // ----- Button 3: start cooking -----
    public void start() {
        if (seconds == 0) {
            System.out.println("[Start button] No time set - nothing to cook.");
        } else {
            System.out.println("[Start button] Cooking for " + seconds
                    + " seconds at level " + powerLevel + ".");
        }
    }

    // ----- Button 4: reset the panel back to its starting state -----
    public void reset() {
        seconds = 0;
        powerLevel = 1;
        System.out.println("[Reset button] Cleared. Time: 0 seconds, Power level: 1.");
    }

    // ----- Test driver: press the buttons in meaningful combinations -----
    public static void main(String[] args) {
        Microwave oven = new Microwave();

        System.out.println("--- Test 1: heat something quickly on low power ---");
        // Press +30s twice -> 60 seconds, leave power at level 1, then start.
        oven.addThirtySeconds();
        oven.addThirtySeconds();
        oven.start();

        System.out.println("\n--- Test 2: reset, then cook longer on high power ---");
        oven.reset();
        // Press +30s three times -> 90 seconds.
        oven.addThirtySeconds();
        oven.addThirtySeconds();
        oven.addThirtySeconds();
        // Switch to level 2 (high power), then start.
        oven.togglePowerLevel();
        oven.start();

        System.out.println("\n--- Test 3: toggling power back to level 1 ---");
        // Press the power button again to switch level 2 -> 1, then start.
        oven.togglePowerLevel();
        oven.start();

        System.out.println("\n--- Test 4: pressing start with no time set ---");
        oven.reset();
        oven.start();
    }
}
