package com.example.library;

import dao.BookDao;
import dao.MemberDao;
import dao.LoanDao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDao bookDao = new BookDao();
        MemberDao memberDao = new MemberDao();
        LoanDao loanDao = new LoanDao();
        int choice = 0;

        do {
            System.out.println("\nLibrary Management System");
            System.out.println("1. List all books");
            System.out.println("2. Add member");
            System.out.println("3. Borrow book");
            System.out.println("4. Return book");
            System.out.println("5. List overdue books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next(); // consume invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    bookDao.listBooks();
                    break;
                case 2:
                    System.out.print("Enter member name: ");
                    sc.nextLine(); // consume newline
                    String memberName = sc.nextLine();
                    memberDao.addMember(memberName);
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    System.out.print("Enter Borrower name: ");
                    sc.nextLine(); // consume newline
                    String borrowerName = sc.nextLine();
                    loanDao.borrowBook(bookId, borrowerName);
                    break;
                case 4:
                    System.out.print("Enter Loan ID: ");
                    int loanId = sc.nextInt();
                    loanDao.returnBook(loanId);
                    break;
                case 5:
                    loanDao.listOverdue();
                    break;
                case 6:
                    System.out.println("Exiting Library System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Enter a number between 1 and 6.");
                    break;
            }

        } while (choice != 6);

        sc.close();
    }
}
