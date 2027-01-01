package org.example.communityequipmentlendingsystemm;

import java.time.LocalDate;

public class LoanData {
    private String loanId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
    private String equipmentId;
    private String borrowerId;

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public void setBorrowerId(String borrowerId) {
        this.borrowerId = borrowerId;
    }
    public LoanData(LoanRecord loan) {
        this.loanId = loan.getLoanId();
        this.loanDate = loan.getLoanDate();
        this.dueDate = loan.getDueDate();
        this.returnDate = loan.getReturnDate();
        this.status = loan.getStatus();
        this.equipmentId = loan.getEquipment().getEquipmentId();
        this.borrowerId = loan.getBorrower().getBorrowerId();
    }
    public LoanRecord toLoanRecord(
            Equipment equipment,
            Borrower borrower) {

        return new LoanRecord(
                loanId,
                loanDate,
                dueDate,
                returnDate,
                status,
                equipment,
                borrower
        );
    }
    public LoanData() {
    }
}
