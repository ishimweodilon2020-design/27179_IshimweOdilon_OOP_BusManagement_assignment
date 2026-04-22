package factory;

import model.*;

public class BusFactory {
    
    public static BusManager createBus(String type, String vehicleId, String vehicleName, 
                                        int capacity, String fuelType, String currentLocation, 
                                        String status, String driverName, String busNumber, 
                                        Route routeAssigned, Object specialAttribute) {
        
        switch (type.toLowerCase()) {
            case "citybus":
                return new CityBus(vehicleId, vehicleName, capacity, fuelType, 
                                  currentLocation, status, driverName, busNumber, 
                                  routeAssigned, (boolean) specialAttribute);
            
            case "expressbus":
                return new ExpressBus(vehicleId, vehicleName, capacity, fuelType, 
                                     currentLocation, status, driverName, busNumber, 
                                     routeAssigned, (boolean) specialAttribute);
            
            case "luxurybus":
                return new LuxuryBus(vehicleId, vehicleName, capacity, fuelType, 
                                    currentLocation, status, driverName, busNumber, 
                                    routeAssigned, (boolean) specialAttribute);
            
            case "schoolbus":
                return new SchoolBus(vehicleId, vehicleName, capacity, fuelType, 
                                    currentLocation, status, driverName, busNumber, 
                                    routeAssigned, (String) specialAttribute);
            
            case "touristbus":
                return new TouristBus(vehicleId, vehicleName, capacity, fuelType, 
                                     currentLocation, status, driverName, busNumber, 
                                     routeAssigned, (boolean) specialAttribute);
            
            case "electricbus":
                return new ElectricBus(vehicleId, vehicleName, capacity, fuelType, 
                                      currentLocation, status, driverName, busNumber, 
                                      routeAssigned, (int) specialAttribute);
            
            default:
                System.out.println("Unknown bus type! Creating default BusManager");
                return new BusManager(vehicleId, vehicleName, capacity, fuelType,
                                     currentLocation, status, driverName, busNumber, routeAssigned);
        }
    }
}