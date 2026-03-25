/**
 * Contains variables that describe qualities of an AidShip
 */
class AidShip extends Ship implements EmergencySupport {
    // Fields (variables)
    private String aidType;
    private int suppliesOnBoard;
    private boolean hasHelipad;

    // Constructor
    public AidShip(String name, String registration_number, double tonnage, int crewSize, String current_port, String aidType, int suppliesOnBoard, boolean hasHelipad) {
        super(name, registration_number, tonnage, crewSize, current_port);
        this.aidType = aidType;
        this.suppliesOnBoard = suppliesOnBoard;
        this.hasHelipad = hasHelipad;
    }

    //Methods for AidShip
    @Override
    public void deployAid() {
        suppliesOnBoard -= 1;
        System.out.println("Aid Ship " + name + " is deploying " + suppliesOnBoard + " units of Medical aid."); //change
    }

    @Override
    public String getEmergencyReadinessReport() {
        String x = "Unavailable";
        if (hasHelipad) {
            x = "Available";
        }
        String y = "\n======================================";
        return "Aid Ship Emergency Report:" + "\nName: " + name + "\nAid Type: Medical" + "\nSupplies on Board: " + suppliesOnBoard + "\nHelipad: " + x + y;
    }

    public void dock(String currentPort) {
        this.currentPort = currentPort;
    }

    private void unloadSupplies() {
        this.suppliesOnBoard = 0;
    }

    public String toString() {
        return "Aid Ship [name=" + name + ", registrationNumber=" + registrationNumber + ", tonnage=" + tonnage + ", crewSize=" + crewSize + ", currentSpeed=0.0" + ", currentPort=" + currentPort + ", AidType=" + aidType + ", suppliesOnBoard=" + suppliesOnBoard + ", hasHelipad=" + hasHelipad + " ]";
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

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public String getCurrentPort() {
        return currentPort;
    }

    public String getAidType() {
        return aidType;
    }

    public int getSuppliesOnBoard() {
        return suppliesOnBoard;
    }

    public boolean getHasHelipad() {
        return hasHelipad;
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

    public void setAidType(String aidType) {
        this.aidType = aidType;
    }

    public void setSuppliesOnBoard(int suppliesOnBoard) {
        this.suppliesOnBoard = suppliesOnBoard;
    }

    public void setHasHelipad(boolean hasHelipad) {
        this.hasHelipad = hasHelipad;
    }

    public boolean isHasHelipad() {
        if (hasHelipad) {
            return true;
        } else {
            return false;
        }
    }
}
