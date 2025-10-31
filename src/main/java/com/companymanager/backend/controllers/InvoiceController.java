package com.companymanager.backend.controllers;

import com.companymanager.backend.models.Invoice;
import com.companymanager.backend.repositories.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/invoices")

public class InvoiceController {

    @Autowired
    private InvoiceRepository invoiceRepository;


    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }



    @PostMapping
    public Invoice createInvoice(@RequestBody Invoice invoice) {

        if (invoice.getStatus() == null) {
            invoice.setStatus("PENDING"); 
        }
        if (invoice.getDueDate() == null) {
            invoice.setDueDate(Instant.now().plusSeconds(30 * 24 * 60 * 60));
        }
        return invoiceRepository.save(invoice);
    }



    public ResponseEntity<Invoice> getInvoiceById(@PathVariable Integer id) {
        Optional<Invoice> invoice = invoiceRepository.findById(id);

        if (invoice.isPresent()) {
            return ResponseEntity.ok(invoice.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }



    @PutMapping("/{id}")
    public ResponseEntity<Invoice> updateInvoice(@PathVariable Integer id, @RequestBody Invoice invoiceDetails) {
        Optional<Invoice> optionalInvoice = invoiceRepository.findById(id);

        if (optionalInvoice.isPresent()) {
            Invoice existingInvoice = optionalInvoice.get();

            existingInvoice.setClientId(invoiceDetails.getClientId());
            existingInvoice.setDepartmentId(invoiceDetails.getDepartmentId());
            existingInvoice.setAmount(invoiceDetails.getAmount());
            existingInvoice.setStatus(invoiceDetails.getStatus());
            existingInvoice.setDescription(invoiceDetails.getDescription());
            existingInvoice.setDueDate(invoiceDetails.getDueDate());

            Invoice updatedInvoice = invoiceRepository.save(existingInvoice);
            return ResponseEntity.ok(updatedInvoice);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoice(@PathVariable Integer id) {
        if (invoiceRepository.existsById(id)) {
            invoiceRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


