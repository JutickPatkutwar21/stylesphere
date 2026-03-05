package com.lucky.stylesphere.entities;

import com.lucky.stylesphere.enums.PaymentStatus;

import lombok.Data;

@Data
public class PaymentDetails {
	private String paymentId;
	private String razorpayPaymentLinkId;
	private String razorpayPaymentLinkReferenceId;
	private String razorpayPaymentLinkStatus;
	private String razorpayPaymentIdZWSP;
	private PaymentStatus status;
}
