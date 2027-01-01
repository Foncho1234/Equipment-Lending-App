package org.example.communityequipmentlendingsystemm;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(
                value = ElectronicEquipment.class,
                name = "Electronic Equipment"
        ),
        @JsonSubTypes.Type(
                value = SportsEquipment.class,
                name = "Sports Equipment"
        )
})
abstract class Equipment {
    private static int equipmentCounter = 100;
    private final String equipmentId;  // Should be in the format EQ-123
    private String name;
    private double purchasePrice;
    private int rentalDays;
    // could make the rate private static final but since the fixed rate can be changed to some other fixed rate at some point,
    // prefer to leave it as it is.
    private double rate;
    private boolean isAvailable;

    public Equipment(String name, double purchasePrice, boolean isAvailable, int rentalDays,
                     double rate) throws InvalidInputException{
        this.equipmentId = "EQ-" + equipmentCounter++;
        setName(name);
        setPurchasePrice(purchasePrice);
        this.isAvailable = isAvailable;
        setRentalDays(rentalDays);
        setRate(rate);
    }

    public Equipment(
            String name,
            double purchasePrice,
            boolean isAvailable,
            int rentalDays,
            double rate,
             String equipmentId) throws InvalidInputException {
        if(equipmentId == null || !equipmentId.matches("^EQ-\\d+$")){
            throw new InvalidInputException("Invalid equipment ID.");
        }
        this.equipmentId = equipmentId;
        int existingId =
                Integer.parseInt(equipmentId.substring(3));
        equipmentCounter = Math.max(equipmentCounter, existingId + 1);
        setName(name);
        setPurchasePrice(purchasePrice);
        this.isAvailable = isAvailable;
        setRentalDays(rentalDays);
        setRate(rate);
    }
    public String getEquipmentId() {
        return equipmentId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) throws InvalidInputException{
        if(name == null || name.isBlank()){
            throw new InvalidInputException("Name cannot be empty");
        }
        this.name = name;
    }
    public double getPurchasePrice() {
        return purchasePrice;
    }
    public void setPurchasePrice(double purchasePrice) throws InvalidInputException {
        if(Double.isNaN(purchasePrice) ||purchasePrice < 0
        || purchasePrice == Double.POSITIVE_INFINITY){ // used strictly less than zero because donated equipment can be loaned at $0.00
            throw new InvalidInputException("Purchase price cannot be negative");
        }
        this.purchasePrice = purchasePrice;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available){
        isAvailable = available;
    }

    public int getRentalDays() {
        return rentalDays;
    }
    public void setRentalDays(int rentalDays)  throws InvalidInputException{
        if(rentalDays <= 0){
            throw new InvalidInputException("Rental Days cannot be zero or less");
        }
        this.rentalDays = rentalDays;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) throws InvalidInputException {
        if(rate < 0 || Double.isNaN(rate) || Double.isInfinite(rate)){
            throw new InvalidInputException("Invalid Rate");
        }
        this.rate = rate;
    }

    public abstract double calculateRentalFee();
    public abstract String getType();

    public String displayDetails(){
       return String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%nDaily Rate: %.2f%n",
                equipmentId, name, purchasePrice, isAvailable, rentalDays, rate);
    }

    @Override
    public String toString() {
        return String.format("Equipment ID: %s%nName: %s%nPurchase Price: %.2f%nAvailability Status: %b%nRental Days: %d%nDaily Rate: %.2f%n",
                equipmentId, name, purchasePrice, isAvailable, rentalDays, rate);
    }
}