package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder // Required for JPA
public class Customer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    private String name;
    private String email;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "created_at")
    private LocalDateTime createdAt; // ✅ expects LocalDateTime
@Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_by")
    private String updatedBy;


    // ===== Private Constructor for Builder =====
    private Customer(Builder builder) {
        this.customerId = builder.customerId;
        this.name = builder.name;
        this.email = builder.email;
        this.mobileNumber = builder.mobileNumber;
    }


    // ===== Static Builder Class =====
    public static class Builder {

        private Long customerId;
        private String name;
        private String email;
        private String mobileNumber;

        private LocalDateTime createdAt; // ✅ expects LocalDateTime
        private LocalDateTime updatedAt;

        private String createdBy;

        private String updatedBy;

        public Builder customerId(Long customerId) {
            this.customerId = customerId;
            return this;
        }

        public  Builder customerId(long customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder mobileNumber(String mobileNumber) {
            this.mobileNumber = mobileNumber;
            return this;
        }
        public Customer build() {
            return new Customer(this);
        }
    }
}
