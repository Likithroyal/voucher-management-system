package com.example.demo.controller;

import com.example.demo.model.Voucher;
import com.example.demo.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Tells Spring this class handles Web Requests
@RequestMapping("/api/vouchers") // The "Address" of this controller
public class VoucherController {

    @Autowired
    private VoucherService voucherService;

    // This handles POST requests (Saving data)
    @PostMapping
    public Voucher addVoucher(@RequestBody Voucher voucher) {
        return voucherService.createVoucher(voucher);
    }

    // This handles GET requests (Retrieving data)
    @GetMapping
    public List<Voucher> getVouchers() {
        return voucherService.getAllVouchers();
    }
    // This handles DELETE requests
// The {id} is a placeholder for the number we want to delete
    @DeleteMapping("/{id}")
    public String deleteVoucher(@PathVariable Long id) {
        voucherService.deleteVoucher(id);
        return "Voucher with ID " + id + " has been deleted!";
    }
    // This handles PUT requests to update data
    @PutMapping("/{id}")
    public Voucher updateVoucher(@PathVariable Long id, @RequestBody Voucher voucherDetails) {
        return voucherService.updateVoucher(id, voucherDetails);
    }
}