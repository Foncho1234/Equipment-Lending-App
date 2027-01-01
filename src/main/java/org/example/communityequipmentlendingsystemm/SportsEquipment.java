package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SportsEquipment extends Equipment /*implements Borrowable*/ {
    private String sportsCategory;
    private int recommendedAge;

    public SportsEquipment(String name, double purchasePrice, boolean isAvailable,
                           int rentalDays, double rate, String sportsCategory, int recommendedAge) throws InvalidInputException{
        super(name, purchasePrice, isAvailable, rentalDays, rate);
        setSportsCategory(sportsCategory);
        setRecommendedAge(recommendedAge);
    }

    @JsonCreator
    public SportsEquipment(
            @JsonProperty("name") String name,
            @JsonProperty("purchasePrice") double purchasePrice,
            @JsonProperty("isAvailable") boolean isAvailable,
            @JsonProperty("rentalDays") int rentalDays,
            @JsonProperty("rate") double rate,
            @JsonProperty("sportsCategory") String sportsCategory,
            @JsonProperty("recommendedAge") int recommendedAge,
            @JsonProperty("equipmentId") String equipmentId) throws InvalidInputException{
        super(name, purchasePrice, isAvailable, rentalDays, rate, equipmentId);
        setSportsCategory(sportsCategory);
        setRecommendedAge(recommendedAge);
    }
    public String getSportsCategory() {
        return sportsCategory;
    }

    public void setSportsCategory(String sportsCategory) throws InvalidInputException {
        if(sportsCategory == null || sportsCategory.isBlank()){
            throw new InvalidInputException("SportsCategory cannot be empty");
        }
        this.sportsCategory = sportsCategory;
    }

    public int getRecommendedAge() {
        return recommendedAge;
    }

    public void setRecommendedAge(int recommendedAge) throws InvalidInputException {
        if(recommendedAge < 1 || recommendedAge > 100){
            throw new InvalidInputException("RecommendedAge must be between 1 and 100");
        }
        this.recommendedAge = recommendedAge;
    }
    @Override
    public double calculateRentalFee() {
        return getPurchasePrice() * getRate() * getRentalDays();
    }
    @Override
    public String getType() {
        return "Sports Equipment";
    }
    @Override
    public String displayDetails() {
       return  String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%n" +
                        "Sports Category: %s%nRecommended Age: %d%nRental Fee: %.2f%nDaily Rate: %.2f%n",
                getEquipmentId(), getName(), getPurchasePrice(), isAvailable(), getRentalDays(), sportsCategory, recommendedAge, calculateRentalFee(), getRate());
    }
    @Override
    public String toString(){
        return String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%n" +
                        "Sports Category: %s%nRecommended Age: %d%nRental Fee: %.2f%nDaily Rate: %.2f%n",
                getEquipmentId(), getName(), getPurchasePrice(), isAvailable(), getRentalDays(), sportsCategory, recommendedAge, calculateRentalFee(), getRate());
    }
}
