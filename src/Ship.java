/**
 * Provides methods and variables for objects of the AidShip class
 */
abstract class Ship implements Navigable {
    String name;
    String registrationNumber;
    double tonnage;
    int crewSize;
    double currentSpeed;
    String currentPort;

    // Constructor
    public Ship(String name, String registrationNumber, double tonnage, int crewSize, String currentPort) {
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.tonnage = tonnage;
        this.crewSize = crewSize;
        this.currentSpeed = 0.0;
        this.currentPort = currentPort;
    }

    //Methods for Ship
    @Override
    public void navigateTo(String destination) {
    }

    @Override
    public void setCurrentSpeed(double speed) {
        System.out.println(speed);
    }

    @Override
    public double getCurrentSpeed(double speed) {
        return speed;
    }

    public void dock(String currentPort) {
        this.currentPort = currentPort;
    }

    public String toString() {
        return "\n Name: " + name + "\n Registration Number: " + registrationNumber + "\n Tonnage: " + tonnage + "\n Crew Size: " + crewSize + "\n Current Port: " + currentPort;
    }

    public String getName() {
        return name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getTonnage() {
        return tonnage;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public String getCurrentPort() {
        return currentPort;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setTonnage(double tonnage) {
        this.tonnage = tonnage;
    }

    public void setCrewSize(int crewSize) {
        this.crewSize = crewSize;
    }

    public void setCurrentPort(String currentPort) {
        this.currentPort = currentPort;
    }
}
