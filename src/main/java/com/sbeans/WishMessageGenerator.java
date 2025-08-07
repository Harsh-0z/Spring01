package com.sbeans;

import java.time.LocalTime;

// This is a Spring Bean, a simple Java class that will be managed by the IoC container.
public class WishMessageGenerator {

    // This is the DEPENDENCY field. It's a private variable that will hold
    // the object injected by Spring. It starts as null.
    private LocalTime time;

    // This is the SETTER METHOD for our "time" property.
    // Spring will automatically call this method because of the <property name="time" ...>
    // tag in the XML. This is how the LocalTime object gets "injected" into this class.
    public void setTime(LocalTime time) {
        System.out.println("WishMessageGenerator.setTime() method called by Spring.");
        this.time = time;
    }

    // This is the default constructor.
    // Spring calls this first to create an empty instance of this class in memory.
    public WishMessageGenerator() {
        System.out.println("WishMessageGenerator default constructor called by Spring.");
    }

    // This is the business method.
    // It uses the 'time' object that was injected by Spring to perform its logic.
    // This method will fail with a NullPointerException if the dependency injection doesn't happen correctly.
    public String showWishMessage(String name ) {
        // Get the current hour from the injected LocalTime object.
        int hour = time.getHour();

        if(hour < 12) {
            return "Good Morning: " + name;
        } else if(hour < 16) {
            return "Good Afternoon: " + name;
        } else if(hour < 20) {
            return "Good Evening: " + name;
        } else {
            return "Good Night: " + name;
        }
    }
}