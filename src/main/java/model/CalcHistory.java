package model;

import java.sql.Timestamp;

public class CalcHistory {
    private int id;
    private int operationId;
    private double operand1;
    private double operand2;
    private double result;
    private Timestamp calcTime;

    public CalcHistory(int id, int operationId, double operand1, double operand2, double result, Timestamp calcTime) {
        this.id = id;
        this.operationId = operationId;
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.result = result;
        this.calcTime = calcTime;
    }

    @Override
    public String toString() {
        return id + " | " + operationId + " | " + operand1 + " | " + operand2 + " | " + result + " | " + calcTime;
    }
}
