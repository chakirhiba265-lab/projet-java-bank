package com.smartbank.app;

import com.smartbank.model.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestJpa {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("smartbank");
             EntityManager em = emf.createEntityManager()) {

            em.createQuery("SELECT a FROM Account a", Account.class)
                    .getResultList()
                    .forEach(a -> System.out.println(
                            a.getCustomer().getLastName() + " | "
                                    + a.getAccountNumber() + " | "
                                    + a.getBalance() + " " + a.getCurrency()));
        }
    }
}