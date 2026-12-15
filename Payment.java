package com.main;

public class Payment {

	private double amount;
	private String paymentMode;
	
	public Payment(double amount,String paymentMode) {
		this.amount=amount;
		this.paymentMode=paymentMode;
	}
	
	public String makePayment() {
		if(amount<=0) {
			return"Invalid amount";
		}
		
		if(paymentMode==null||paymentMode.isEmpty()) {
			return"Select payment method";
		}
		return "Payment Successful";
	}
}
