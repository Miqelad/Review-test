package com.example.paymentreview.repository;

import com.example.paymentreview.entity.Payment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Payment payment) {
        if (payment.getId() == null) {
            entityManager.persist(payment);
        } else {
            entityManager.merge(payment);
        }
    }

    public List<Payment> findByUserId(Long userId) {
        return entityManager.createQuery("SELECT p FROM Payment p WHERE p.userId = :userId", Payment.class)
                .setParameter("userId", userId)
                .getResultList();
    }
}
