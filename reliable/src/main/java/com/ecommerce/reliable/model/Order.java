package com.ecommerce.reliable.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="orders")
@Data
@EqualsAndHashCode(exclude = "payment")
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @Email
    @Column(nullable = false)
    private String email;
    @OneToMany(mappedBy = "order",cascade = {CascadeType.MERGE,CascadeType.PERSIST})
    private List<OrderItem> orderItems=new ArrayList<>();

    private LocalDate orderDate;

    @OneToOne
    @JoinColumn(name="payment_id")
    private Payment payment;

    private Double totalAmount;
    private String orderStatus;

    @ManyToOne
    @JoinColumn(name="address_id")
    private Address address;
}
