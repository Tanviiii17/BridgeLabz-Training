package com.capgemini.training.programmingelement.level1;
class Q7VolumeOfEarth {

    public static void main(String[] args) {

        // Store the radius of Earth in kilometers
        double radiusKm = 6378;

        // Store the value of pi
        double pi = 3.14159;

        // Calculate volume in cubic kilometers
        double volumeKm = (4.0 / 3.0) * pi * radiusKm * radiusKm * radiusKm;

        // Convert radius into miles
        double radiusMiles = radiusKm * 0.621371;

        // Calculate volume in cubic miles
        double volumeMiles = (4.0 / 3.0) * pi * radiusMiles * radiusMiles * radiusMiles;

        // Display the results
        System.out.println("The volume of earth in cubic kilometers is " +
                volumeKm + " and cubic miles is " + volumeMiles);
    }
}
