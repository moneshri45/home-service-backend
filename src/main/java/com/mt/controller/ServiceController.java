package com.mt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mt.entity.Service;
import com.mt.repository.ServiceRepository;

import java.util.List;

@RestController
//@CrossOrigin(origins = "http://localhost:5173")
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepo;

    // Add service (Admin)
    @PostMapping("/addService")
    public Service addService(@RequestBody Service service) {
        return serviceRepo.save(service);
    }

    // View services (User)
    @GetMapping("/services")
    public List<Service> getServices() {
        return serviceRepo.findAll();
    }
}
