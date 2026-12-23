package org.example.communityequipmentlendingsystemm;

public class Borrower {
    private static int idCounter = 100;
    private final String borrowerId;
    private String fullName;
    private String phoneNumber;

    public Borrower( String fullName, String phoneNumber) throws InvalidInputException {
        if(fullName == null || phoneNumber == null ||
        fullName.isBlank() || phoneNumber.isBlank()){
            throw new InvalidInputException();
        }
        setFullName(fullName);
        //this.fullName = fullName;
        setPhoneNumber(phoneNumber);
        //this.phoneNumber = phoneNumber;
        this.borrowerId = "BW-" + idCounter++;
    }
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
    public void setPhoneNumber(String phoneNumber) throws InvalidInputException{
        if(phoneNumber.isEmpty()){
            throw new InvalidInputException();
        }
        this.phoneNumber = phoneNumber;
    }
    public void displayBorrower(){
        System.out.printf("Borrower ID: %s%nFull Name: %s%nPhone Number: %s%n", borrowerId,  fullName, phoneNumber);
    }
    @Override
    public String toString(){
        return String.format("Borrower ID: %s%nFull Name: %s%nPhone Number: %s%n", borrowerId,  fullName, phoneNumber);
    }
}
