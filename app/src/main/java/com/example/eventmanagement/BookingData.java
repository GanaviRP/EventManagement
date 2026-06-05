package com.example.eventmanagement;
/*
public class BookingData {
    private int id;
    private String customerName;
    private String phoneNumber;
    private String eventType;
    private String eventDate;

    public BookingData(int id, String customerName, String phoneNumber, String eventType, String eventDate) {
        this.id = id;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.eventType = eventType;
        this.eventDate = eventDate;
    }

    // Getters for each field
    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEventType() {
        return eventType;
    }

    public String getEventDate() {
        return eventDate;
    }
}

// BookingData.java
public class BookingData {
    private final int id;
    private final String customerName;
    private final String phoneNumber;
    private final String eventType;
    private final String eventDate;

    public BookingData(int id, String customerName, String phoneNumber, String eventType, String eventDate) {
        this.id = id;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.eventType = eventType;
        this.eventDate = eventDate;
    }

    // Getters for accessing data
    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEventType() {
        return eventType;
    }

    public String getEventDate() {
        return eventDate;
    }
}
*/
public class BookingData {
    private int id;
    private String customerName;
    private String phoneNumber;
    private String eventType;
    private String eventDate;
    private int eventImageRes;  // Resource ID for the event image

    public BookingData(int id, String customerName, String phoneNumber, String eventType, String eventDate, int eventImageRes) {
        this.id = id;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.eventType = eventType;
        this.eventDate = eventDate;
        this.eventImageRes = eventImageRes;  // Set the image resource
    }

    public BookingData(int bookingId, int userId, String eventType, String eventDate) {
    }

    // Getters for each field
    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEventType() {
        return eventType;
    }

    public String getEventDate() {
        return eventDate;
    }

    public int getEventImageRes() {
        return eventImageRes;  // Get the image resource
    }
}
