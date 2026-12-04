
package com.luminar.service;

import java.util.List;

import com.luminar.entity.PaymentDetails;

public interface PaymentDetailsService {

    PaymentDetails savePayment(PaymentDetails payment);

    List<PaymentDetails> getAllPayments();

    PaymentDetails getPaymentById(Integer id);

    PaymentDetails updatePayment(Integer id, PaymentDetails payment);

    void deletePayment(Integer id);
}
