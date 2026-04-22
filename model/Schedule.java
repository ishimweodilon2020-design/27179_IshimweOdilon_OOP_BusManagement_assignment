package model;

import java.util.Date;

public class Schedule {
    private String scheduleId;
    private BusManager bus;
    private Date departureTime;
    private Date arrivalTime;
    private Route route;
    
    public Schedule() {
        this.scheduleId = "Unknown";
        this.bus = null;
        this.departureTime = null;
        this.arrivalTime = null;
        this.route = null;
    }
    
    public Schedule(String scheduleId, BusManager bus, Date departureTime, 
                    Date arrivalTime, Route route) {
        this.scheduleId = scheduleId;
        this.bus = bus;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.route = route;
    }
    
    // Getters
    public String getScheduleId() { return scheduleId; }
    public BusManager getBus() { return bus; }
    public Date getDepartureTime() { return departureTime; }
    public Date getArrivalTime() { return arrivalTime; }
    public Route getRoute() { return route; }
    
    // Setters
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }
    public void setBus(BusManager bus) { this.bus = bus; }
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(Date arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setRoute(Route route) { this.route = route; }
    
    @Override
    public String toString() {
        return "Schedule ID: " + scheduleId + " | Bus: " + bus.getBusNumber() + 
               " | Route: " + route.getRouteId() + " | Departure: " + departureTime;
    }
}