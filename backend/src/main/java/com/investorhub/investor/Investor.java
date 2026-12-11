package com.investorhub.investor;

import com.investorhub.common.BaseEntity;
import com.investorhub.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "investors")
public class Investor extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "assigned_sales_user_id")
    private User assignedSalesUser;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 320)
    private String email;

    @Column(name = "phone", length = 32)
    private String phone;

    @Column(name = "country", length = 100)
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private InvestorStatus status = InvestorStatus.PENDING;

    protected Investor() {
    }

    public Investor(String firstName, String lastName, String email, String phone, String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.country = country;
    }

    public void update(String firstName, String lastName, String phone, String country) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.country = country;
    }

    public void assignSales(User salesUser) { this.assignedSalesUser = salesUser; }
    public void setStatus(InvestorStatus status) { this.status = status; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCountry() { return country; }
    public InvestorStatus getStatus() { return status; }
    public User getAssignedSalesUser() { return assignedSalesUser; }
}
