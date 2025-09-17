package model;

import java.sql.Date;

public class Loan {
    private int loanId, bookId;
    private String borrower;
    private Date loanDate, returnDate;

    public Loan(int loanId, int bookId, String borrower, Date loanDate, Date returnDate) {
        this.loanId = loanId; this.bookId = bookId; this.borrower = borrower;
        this.loanDate = loanDate; this.returnDate = returnDate;
    }

    public String toCSV() {
        return loanId + "," + bookId + "," + borrower + "," + loanDate + "," + returnDate + "\n";
    }

    @Override
    public String toString() {
        return loanId + " | " + bookId + " | " + borrower + " | " + loanDate + " | " + returnDate;
    }
}

