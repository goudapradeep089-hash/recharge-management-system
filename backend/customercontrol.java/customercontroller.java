package com.example.rechargebackend.controller;

import com.example.rechargebackend.model.Customer;
import com.example.rechargebackend.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@CrossOrigin
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepository repo;

    @PostMapping
    public Customer addCustomer(@RequestBody Customer c){ return repo.save(c); }

    @GetMapping
    public List<Customer> getAll(){ return repo.findAll(); }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable String id){ return repo.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Customer update(@PathVariable String id, @RequestBody Customer c){
        c.setId(id); return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public Map<String,String> delete(@PathVariable String id){
        repo.deleteById(id); return Map.of("message","Customer deleted");
    }

    @GetMapping("/dashboard/stats")
    public Map<String,Object> stats(){
        long total = repo.count();
        long active = repo.findByPaymentStatus("Paid").size();
        long inactive = total-active;
        double revenue = repo.findByPaymentStatus("Paid").stream().mapToDouble(Customer::getPackagePrice).sum();
        return Map.of("total",total,"active",active,"inactive",inactive,"revenue",revenue);
    }

    @GetMapping("/dashboard/revenue")
    public List<Map<String,Object>> revenueByPackage(){
        Map<String,Double> map = new HashMap<>();
        repo.findByPaymentStatus("Paid").forEach(c -> map.put(c.getPackageType(),
            map.getOrDefault(c.getPackageType(),0.0)+c.getPackagePrice()));
        return map.entrySet().stream().map(e->Map.of("_id",e.getKey(),"revenue",e.getValue())).collect(Collectors.toList());
    }
}
