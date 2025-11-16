package com.example.BillingService.Controllers;


import com.example.BillingService.Models.Medicine;
import com.example.BillingService.Repository.BillingRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bill")
public class Controller {
private final BillingRepository repo;

    public Controller(BillingRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/addbill")
    public Medicine add(@RequestBody Medicine medicine){
        return repo.save(medicine);

    }

}
