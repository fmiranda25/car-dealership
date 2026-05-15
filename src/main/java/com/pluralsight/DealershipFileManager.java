package com.pluralsight;

import java.io.*;
import java.util.ArrayList;


public class DealershipFileManager {
    static ArrayList<Vehicle> inventory = new ArrayList<>();

    public static ArrayList<Vehicle> getDealership() {
        try {
            FileReader fileReader = new FileReader("vehicles.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line;
            boolean checkFirstLine = true;
            while ((line = bufferedReader.readLine()) != null) {
                if (checkFirstLine) {
                    checkFirstLine = false;
                    continue;
                }
                String[] vehicleAttributes = line.split("\\|");
                Vehicle currentVehicle = new Vehicle();
                currentVehicle.setVin(Integer.parseInt(vehicleAttributes[0]));
                currentVehicle.setYear(Integer.parseInt(vehicleAttributes[1]));
                currentVehicle.setMake(vehicleAttributes[2]);
                currentVehicle.setModel(vehicleAttributes[3]);
                currentVehicle.setColor(vehicleAttributes[4]);
                currentVehicle.setVehicleType(vehicleAttributes[5]);
                currentVehicle.setOdometer(Integer.parseInt(vehicleAttributes[6]));
                currentVehicle.setPrice(Double.parseDouble(vehicleAttributes[7]));
                inventory.add(currentVehicle);


            }
            bufferedReader.close();





        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return inventory;
    }

    public void saveDealership(String dealership) {

    }
}
