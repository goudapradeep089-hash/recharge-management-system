package com.example.rechargebackend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.util.Date;

@Data
@Document(collection = "customers")
public class Customer {
    @Id
    private String id;
    private String name;
    private String phone;
    private String vcNumber;
    private String packageType;
    private double packagePrice;
    private String paymentMethod;
    private String paymentStatus;
    private Date paymentDate;
}
