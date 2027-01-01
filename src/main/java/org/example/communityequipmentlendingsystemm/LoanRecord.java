package org.example.communityequipmentlendingsystemm;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanRecord {
    private static int loanCounter = 100;
    public static final String STATUS_ACTIVE = "Active";
    public static final String STATUS_CLOSED = "Closed";
    private final String loanId;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private String status;// Active or Closed
    private Equipment equipment;
    private Borrower borrower;
    private LocalDate dueDate;

    public LoanRecord(LocalDate loanDate, Equipment equipment, Borrower borrower) throws InvalidInputException {
        setLoanDate(loanDate);
        if(equipment == null || borrower == null){
            throw new InvalidInputException("Equipment or borrower cannot be null");
        }
        this.equipment = equipment;
        this.borrower = borrower;
        this.loanId = "LN-" + loanCounter++;
    }

    @JsonCreator
    public LoanRecord(
            @JsonProperty("loanId") String loanId,
            @JsonProperty("loanDate") LocalDate loanDate,
            @JsonProperty("dueDate") LocalDate dueDate,
            @JsonProperty("returnDate") LocalDate returnDate,
            @JsonProperty("status") String status,
            @JsonProperty("equipment") Equipment equipment,
            @JsonProperty("borrower") Borrower borrower) {
        if (loanId == null || !loanId.matches("^LN-\\d+$")) {
            throw new IllegalArgumentException("Invalid loan ID");
        }

        if (equipment == null || borrower == null) {
            throw new IllegalArgumentException("Equipment or borrower cannot be null");
        }

        this.loanId = loanId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
        this.equipment = equipment;
        this.borrower = borrower;

// Update the counter to avoid generating duplicate loan IDs
        int idNumber = Integer.parseInt(loanId.substring(3));
        loanCounter = Math.max(loanCounter, idNumber + 1);

    }
    public String getLoanId() {
        return loanId;
    }
    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setLoanDate(LocalDate loanDate) throws InvalidInputException {
        if(loanDate == null || loanDate.isAfter(LocalDate.now())){
            throw new InvalidInputException("loan date is invalid");
        }
        this.loanDate = loanDate;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }
   public void setReturnDate(LocalDate returnDate) throws InvalidInputException{
       if(returnDate != null && returnDate.isBefore(getLoanDate())){
           throw new InvalidInputException("returnDate is invalid");
       }
       this.returnDate = returnDate ;
   }
   public String getStatus() {
        return status;
    }
    /*public void setStatus(String status) {
        this.status = status;
    }*/

    public Equipment getEquipment() {
        return equipment;
    }
    public Borrower getBorrower() {
        return borrower;
    }
    public String createLoan() throws InvalidInputException{
        //Record the loan date and expected return date
        if(!equipment.isAvailable()){
            throw new InvalidInputException("equipment is invalid");
        }
        if (status != null){
            throw new InvalidInputException("status is already active");
        }
        this.dueDate = this.loanDate.plusDays(equipment.getRentalDays());
        // Set the loan status to active and update availability
        this.status = STATUS_ACTIVE;
        this.equipment.setAvailable(false);
        //Associate the loan with the borrower
         return String.format("%s (Phone: %s) has rented equipment %s on %s and is due on %s.%n",
                borrower.getFullName(), borrower.getPhoneNumber(), equipment.getName(), this.loanDate, this.dueDate);
    }
    public String closeLoan() throws InvalidInputException{
        if(!STATUS_ACTIVE.equals(status)){
            throw new InvalidInputException("Only an active loan can be closed.");
        }
        //Record the return date
        long daysBetween = ChronoUnit.DAYS.between(loanDate, LocalDate.now());
        this.returnDate = LocalDate.now();
        long daysOverDue = daysBetween - equipment.getRentalDays();
        String message = String.format("%s returned on %s is now available.%n", equipment.getName(),  this.returnDate);
        if(daysBetween > equipment.getRentalDays()){
            message += String.format("This %s is %d days overdue.%n", equipment.getName(), daysOverDue);
        }
        // Set the loan status to closed and update availability
        this.status = STATUS_CLOSED;
        this.equipment.setAvailable(true);
        //Record the equipment is available and date that it was returned (to determine if it was overdue or not)
        return message;
    }
}
