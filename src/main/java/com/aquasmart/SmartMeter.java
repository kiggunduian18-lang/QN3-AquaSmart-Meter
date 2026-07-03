package com.aquasmart;

public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double initialBalance) {
        this.meterId = meterId;
        this.creditBalance = initialBalance;
        this.valveOpen = true;
    }

    // Getters and Setters
    public String getMeterId() {
        return meterId;
    }
    public double getCreditBalance() {
        return creditBalance;
    }
    public boolean isValveOpen() {
        return valveOpen;
    }

    public double loadToken(double amount) {
        if (amount > 0) {
            creditBalance += amount;
            if (!this.valveOpen) {
                this.valveOpen = true;
            }
            return creditBalance;
        } else {
            throw new IllegalArgumentException("Give a positive amount");
        }
    }

    public boolean recordConsumption(double litres) {
        final double costPerLitre = 50; // Cost in UGX

        double cost = litres * costPerLitre;
        this.creditBalance -= cost;

        if (this.creditBalance <= 0) {
            this.creditBalance = 0;
            this.valveOpen = false;
            return false;
        }
        return true;
    }
}