/**
 * Provides methods for the Ship class
 */
interface Navigable {
    public void navigateTo(String destination);

    public void setCurrentSpeed(double speed);

    public double getCurrentSpeed(double speed); //Change
}
