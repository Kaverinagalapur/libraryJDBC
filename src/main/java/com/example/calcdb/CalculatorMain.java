package com.example.calcdb;

import dao.CalcOperationDao;
import dao.CalcHistoryDao;
import model.CalcOperation;
import model.CalcHistory;

import java.util.List;
import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CalcOperationDao opDao = new CalcOperationDao();
        CalcHistoryDao histDao = new CalcHistoryDao();
        int choice = 0;

        do {
            System.out.println("\nCalculator CLI");
            System.out.println("1. List operations");
            System.out.println("2. Add custom operation");
            System.out.println("3. Perform calculation");
            System.out.println("4. Load calculation history");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (sc.hasNextInt()) choice = sc.nextInt();
            else { System.out.println("Invalid input!"); sc.next(); continue; }

            switch (choice) {
                case 1:
                    List<CalcOperation> ops = opDao.listOperations();
                    System.out.println("ID | Operation Name");
                    for (CalcOperation o : ops) System.out.println(o.getId() + " | " + o.getName());
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter operation name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter expression (optional): ");
                    String expr = sc.nextLine();
                    opDao.addOperation(name, expr);
                    break;

                case 3:
                    System.out.print("Enter Operation ID: ");
                    int opId = sc.nextInt();
                    System.out.print("Enter operand 1: ");
                    double op1 = sc.nextDouble();
                    System.out.print("Enter operand 2: ");
                    double op2 = sc.nextDouble();
                    double res = op1 + op2; // simple addition example
                    histDao.saveCalculation(opId, op1, op2, res);
                    System.out.println("Result: " + res);
                    break;

                case 4:
                    List<CalcHistory> history = histDao.loadHistory();
                    System.out.println("ID | OpID | Operand1 | Operand2 | Result | Timestamp");
                    for (CalcHistory c : history) System.out.println(c);
                    break;

                case 5:
                    System.out.println("Exiting calculator...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

