package com.luminar.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_details")
public class PaymentDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "payment_id")
	private Integer paymentId;

	@ManyToOne
	@JoinColumn(name = "sale_id")
	private SalesDetails salesDetails;

	@DateTimeFormat(pattern = "yyyy-MM-dd")

	@Column(name = "payment_date")
	private Date paymentDate;

	@Column(name = "payement_mode")
	private String payementMode;

	
	public PaymentDetails() {

	}


	public Integer getPaymentId() {
		return paymentId;
	}


	public void setPaymentId(Integer paymentId) {
		this.paymentId = paymentId;
	}


	public SalesDetails getSalesDetails() {
		return salesDetails;
	}


	public void setSalesDetails(SalesDetails salesDetails) {
		this.salesDetails = salesDetails;
	}


	public Date getPaymentDate() {
		return paymentDate;
	}


	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}


	public String getPayementMode() {
		return payementMode;
	}


	public void setPayementMode(String payementMode) {
		this.payementMode = payementMode;
	}
	

}