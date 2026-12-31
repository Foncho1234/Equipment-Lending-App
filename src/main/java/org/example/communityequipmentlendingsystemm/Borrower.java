package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Borrower {
    private static int idCounter = 100;
    private final String borrowerId;
    private String fullName;
    private String phoneNumber;
    private String streetAddress;
    private String city;
    private String province;
    private String postalCode;


    public Borrower(String fullName, String phoneNumber,
                    String streetAddress, String city,
                    String province, String postalCode) throws InvalidInputException {

        this("BW-" + idCounter++, fullName, phoneNumber,
                streetAddress, city, province, postalCode);
    }
    @JsonCreator
    public Borrower(
            @JsonProperty("borrowerId") String borrowerId,
            @JsonProperty("fullName") String fullName,
            @JsonProperty("phoneNumber") String phoneNumber,
            @JsonProperty("streetAddress") String streetAddress,
            @JsonProperty("city") String city,
            @JsonProperty("province") String province,
            @JsonProperty("postalCode") String postalCode) throws InvalidInputException {

        if (borrowerId == null || !borrowerId.matches("^BW-\\d+$")) {
            throw new InvalidInputException("Invalid borrower ID.");
        }
        this.borrowerId = borrowerId;
        int existingId = Integer.parseInt(borrowerId.substring(3));
        idCounter = Math.max(idCounter, existingId + 1);
        if(fullName == null || phoneNumber == null ||
                streetAddress == null || city == null ||
                province == null || postalCode == null ||
                fullName.isBlank() || phoneNumber.isBlank() ||
                streetAddress.isBlank() || city.isBlank() ||
                province.isBlank() || postalCode.isBlank()){
            throw new InvalidInputException();
        }
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
        setStreetAddress(streetAddress);
        setCity(city);
        setProvince(province);
        setPostalCode(postalCode);
    }
    /*public Borrower( String fullName, String phoneNumber,
                     String streetAddress, String city, String province, String postalCode) throws InvalidInputException {

        if(fullName == null || phoneNumber == null ||
                streetAddress == null || city == null ||
                province == null || postalCode == null ||
                fullName.isBlank() || phoneNumber.isBlank() ||
                streetAddress.isBlank() || city.isBlank() ||
                province.isBlank() || postalCode.isBlank()){
            throw new InvalidInputException();
        }
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
        setStreetAddress(streetAddress);
        setCity(city);
        setProvince(province);
        setPostalCode(postalCode);
        this.borrowerId = "BW-" + idCounter++;
    }*/
    public String getBorrowerId() {
        return borrowerId;
    }
    public String getFullName() {
        return fullName;
    }
   public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public String getProvince() {
        return province;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setStreetAddress(String streetAddress) throws InvalidInputException {
        if(streetAddress.isEmpty()){
            throw new InvalidInputException();
        }
        this.streetAddress = streetAddress;
    }

    public void setCity(String city) throws InvalidInputException {
        if(city.isBlank()){
            throw new InvalidInputException("City cannot be blank");
        }
        this.city = city;
    }

    public void setProvince(String province) throws InvalidInputException {
        if(province.isBlank()){
            throw new InvalidInputException("Province cannot be blank");
        }
        this.province = province;
    }

    public void setPostalCode(String postalCode) throws InvalidInputException {
        if (postalCode == null || postalCode.isBlank()) {
            throw new InvalidInputException("Postal code cannot be null.");
        }

        String formatted = postalCode.trim().toUpperCase();

        if (!formatted.matches("^[A-Z]\\d[A-Z] \\d[A-Z]\\d$")) {
            throw new InvalidInputException("Postal code must be in the format A1A 1A1.");
        }

        this.postalCode = formatted;
    }

    public void setPhoneNumber(String phoneNumber) throws InvalidInputException{
        if(phoneNumber.isBlank()){
            throw new InvalidInputException();
        }
        this.phoneNumber = phoneNumber;
    }
    public void displayBorrower(){
        System.out.printf("Borrower ID: %s%nFull Name: %s%nPhone Number: %s%n Street Address: %s%n City: %s%n Province: %s%n Postal Code: %s%n",
                borrowerId,  fullName, phoneNumber,  streetAddress, city, province, postalCode);
    }
    @Override
    public String toString(){
        return String.format("Borrower ID: %s%nFull Name: %s%nPhone Number: %s%n", borrowerId,  fullName, phoneNumber);
    }
}
