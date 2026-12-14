package com.calculator;

public class IssueDemo {

    private String unusedMessage = "Hello";

    public boolean checkRole(String role) {
        return role == "admin";
    }

    public int calculateDiscount(int price) {
        if (price > 1000) {
            return price - 100;
        } else {
            return price - 100;
        }
    }

    public void printResult(int value) {
        System.out.println("Result: " + value);
    }

    public void emptyMethod() {
    }

}
