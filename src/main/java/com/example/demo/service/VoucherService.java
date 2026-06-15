package com.example.demo.service;

import com.example.demo.model.Voucher;
import com.example.demo.repository.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Tells Spring this is where the logic lives
public class VoucherService {

    @Autowired // This "injects" the repository so we can use it here
    private VoucherRepository voucherRepository;

    // Logic to save a voucher
    public Voucher createVoucher(Voucher voucher) {
        return voucherRepository.save(voucher);
    }

    // Logic to get all vouchers
    public List<Voucher> getAllVouchers() {
        return voucherRepository.findAll();
    }
    // Logic to delete a voucher by its ID
    public void deleteVoucher(Long id) {
        voucherRepository.deleteById(id);
    }
    // Logic to update an existing voucher
    public Voucher updateVoucher(Long id, Voucher updatedVoucher) {
        // 1. Find the voucher by ID. If not found, throw an error.
        Voucher existingVoucher = voucherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voucher not found with id: " + id));

        // 2. Update the fields
        existingVoucher.setCode(updatedVoucher.getCode());
        existingVoucher.setDiscountAmount(updatedVoucher.getDiscountAmount());
        existingVoucher.setStoreName(updatedVoucher.getStoreName());

        // 3. Save the updated version back to the database
        return voucherRepository.save(existingVoucher);
    }
}
