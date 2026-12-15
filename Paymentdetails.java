package com.main;

public class Paymentdetails {

	    private double amount;
	    private String paymentMode;

	    public void PaymentDetails(double amount, String paymentMode) {
	        this.amount = amount;
	        this.paymentMode = paymentMode;
	    }

	    public double getAmount() {
	        return amount;
	    }

	    public String getPaymentMode() {
	        return paymentMode;
	    }
	}


