package com.example.demo.repository;

import com.example.demo.model.Voucher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Tells Spring this is the data access layer
public interface VoucherRepository extends JpaRepository<Voucher, Long> {
    // That's it!
    // JpaRepository gives you save(), findAll(), deleteById() for free.
}