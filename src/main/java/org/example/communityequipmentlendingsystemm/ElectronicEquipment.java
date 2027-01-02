package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ElectronicEquipment extends Equipment/* implements Borrowable*/{
    private double powerRating;
    private boolean warranty;

    public ElectronicEquipment(String name, double purchasePrice, boolean isAvailable,
                               double rate, int rentalDays, double powerRating, boolean warranty) throws InvalidInputException {
        super(name, purchasePrice, isAvailable, rentalDays, rate);
        setPowerRating(powerRating);
        setWarranty(warranty);
    }

    @JsonCreator
    public ElectronicEquipment(
            @JsonProperty("name") String name,
            @JsonProperty("purchasePrice") double purchasePrice,
            @JsonProperty("isAvailable") boolean isAvailable,
            @JsonProperty("rate") double rate,
            @JsonProperty("rentalDays") int rentalDays,
            @JsonProperty("powerRating") double powerRating,
            @JsonProperty("warranty") boolean warranty,
            @JsonProperty("equipmentId") String equipmentId) throws InvalidInputException {
        super(name, purchasePrice, isAvailable, rentalDays, rate, equipmentId);
        setPowerRating(powerRating);
        setWarranty(warranty);
    }
    public double getPowerRating() {
        return powerRating;
    }
    public void setPowerRating(double powerRating) throws InvalidInputException {
        if(powerRating <= 0 || Double.isNaN(powerRating) ||
        Double.isInfinite(powerRating)) {
            throw new InvalidInputException("Power rating should be a positive number");
        }
        this.powerRating = powerRating;
    }
    public boolean isWarranty() {
        return warranty;
    }
    public void setWarranty(boolean warranty) throws InvalidInputException{
        if(!warranty){
            throw new InvalidInputException("Warranty should be true for electronic equipment");
        }
        this.warranty = warranty;
    }

    @Override
    public double calculateRentalFee(){
        double maintenanceFee = 36.89;
        double dailyRate = getPurchasePrice() * getRate();
        return (dailyRate * getRentalDays()) + maintenanceFee;
    }

    @Override
    public String getType() {
        return "Electronic Equipment";
    }

    @Override
    public String displayDetails() {
       return String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%n" +
                        "Power Rating: %.2f%nWarranty: %b%nRental Fee: %.2f%nDaily Rate: %.2f%n",
                getEquipmentId(), getName(), getPurchasePrice(), isAvailable(), getRentalDays(), powerRating, warranty, calculateRentalFee(), getRate());
    }
    @Override
    public String toString(){
        return String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%n" +
                        "Power Rating: %.2f%nWarranty: %b%nRental Fee: %.2f%nDaily Rate: %.2f%n",
                getEquipmentId(), getName(), getPurchasePrice(), isAvailable(), getRentalDays(), powerRating, warranty, calculateRentalFee(), getRate());
    }

}