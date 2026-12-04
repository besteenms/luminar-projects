
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.PaymentDetails;
import com.luminar.repository.PaymentDetailsRepository;

@Service
public class PaymentDetailsServiceImpl implements PaymentDetailsService {

    @Autowired
    private PaymentDetailsRepository paymentDetailsRepository;

    @Override
    public PaymentDetails savePayment(PaymentDetails payment) {
        return paymentDetailsRepository.save(payment);
    }

    @Override
    public List<PaymentDetails> getAllPayments() {
        return paymentDetailsRepository.findAll();
    }

    @Override
    public PaymentDetails getPaymentById(Integer id) {
        return paymentDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public PaymentDetails updatePayment(Integer id, PaymentDetails payment) {

        PaymentDetails existingPayment =
                paymentDetailsRepository.findById(id).orElse(null);

        if (existingPayment != null) {
            existingPayment.setPayementMode(payment.getPayementMode());
            existingPayment.setPaymentDate(payment.getPaymentDate());
            existingPayment.setSalesDetails(payment.getSalesDetails());

            return paymentDetailsRepository.save(existingPayment);
        }

        return null;
    }

    @Override
    public void deletePayment(Integer id) {
        paymentDetailsRepository.deleteById(id);
    }
}
