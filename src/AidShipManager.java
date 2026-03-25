import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Contains the methods for AidShipManager
 * Also contains an ArrayList of AidShip that can be modified using the AidShipManager methods
 */
class AidShipManager {
    public String dataFilename = "data/aid_ships.csv";
    ArrayList<AidShip> list = new ArrayList<AidShip>();

    public boolean addAidShip(AidShip a){
        if(a != null){
            list.add(a);
            addAidShipLineToFile(convertAidShipToLine(a, ","));
            return true;
        }
        return false;
    }

    /**
     * scans the csv file
     */
    public void loadAidShips() {
        Scanner scanner = null;
        try {
            String line;
            AidShip aidShip;
            scanner = new Scanner(new File(dataFilename));
            line = scanner.nextLine();
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                aidShip = convertLineToAidShip(line, ",");
                if(aidShip != null){
                    list.add(aidShip);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading clients file: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    /**
     * Traverses the ArrayList to find an AidShip with a certain registraion number
     * @param registrationNumber
     * @return aidShip
     */
    public AidShip findAidShip (String registrationNumber) {
        for(AidShip aidShip : list){
            if(aidShip.getRegistrationNumber().equals(registrationNumber)){
                return aidShip;
            }
        }
        return null;
    }

    /**
     * Checks to see whether or not an AidShip in the ArrayList
     * @param registrationNumber
     * @return boolean
     */
    public boolean isAidShipExists(String registrationNumber) {
        if (findAidShip (registrationNumber) == null) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * Changes the attributes of an AidShip if it exists
     * @param aidShip
     * @return whether or not the AidShip exists
     */
    public boolean updateAidShip (AidShip aidShip) {
        if (aidShip != null) {
            saveDataToFile();
            return true;
        } else {
            return false;
        }
    }

    /**
     * Deletes an Aidship if it exists
     * @param aidShip
     * @return whether or not the AidShip exists
     */
    public boolean deleteAidShip (AidShip aidShip) {
        if (aidShip != null) {
            saveDataToFile();
            list.remove(aidShip);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Prints the number of ships in the ArrayList
     */
    public void saveDataToFile() {
        System.out.println(list.size() + " ships saved to file.");
    }

    /**
     * converts a string to an AidShip
     * @param line
     * @param delimiter
     * @return an AidShip object
     */
    public AidShip convertLineToAidShip(String line, String delimiter) {
        String[] fields = line.split(delimiter);
        if(fields.length != 8){
            return null;
        }
        return new AidShip(fields[0], fields[1], Double.parseDouble(fields[2]), Integer.parseInt(fields[3]), fields[4], fields[5], Integer.parseInt(fields[6]), Boolean.parseBoolean(fields[7]));
    }

    /**
     * converts an AidShip to a string
     * @param a
     * @param delimiter
     * @return a string representing an AidShip
     */
    private String convertAidShipToLine(AidShip a, String delimiter) {
        return a.getName() + delimiter + a.getRegistrationNumber() + delimiter + a.getTonnage() + delimiter + a.getCrewSize() + delimiter + a.getCurrentPort() + delimiter + a.getAidType() + delimiter + a.getSuppliesOnBoard() + delimiter + a.isHasHelipad();
    }

    /**
     * Converts the ArrayList to a string
     * @return a string representing the ArrayList
     */
    public String toString() {
        String allShips = "";
        for(AidShip aidShip : list){
            allShips += convertAidShipToLine(aidShip, ",");
            allShips += "\n";
        }
        return allShips;
    }

    /**
     * adds text to the csv file
     * @param line
     */
    private void addAidShipLineToFile(String line){
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(dataFilename, true));
            bw.newLine();
            bw.write(line);
            bw.close();
        } catch (IOException e) {
            System.out.println("Error writing to clients file: " + e.getMessage());
        }
    }

    /**
     * gives the ArrayList of AidShip objects
     * @return the ArrayList of AidShip objects
     */
    public ArrayList<AidShip> getAidShipList() {
        return list;
    }
}