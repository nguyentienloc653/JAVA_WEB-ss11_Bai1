package com.example.logistics;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }

        double weightFee;
        if (weightKg <= 1) {
            weightFee = 50_000;
        } else {
            weightFee = 50_000 + (Math.ceil(weightKg - 1) * 10_000);
        }

        double distanceFee;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            distanceFee = distanceKm * 5_000;
        } else {
            distanceFee = distanceKm * 4_000;
        }

        return weightFee + distanceFee;
    }
}
