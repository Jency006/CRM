package com.investorhub.lead;

import com.investorhub.common.BaseEntity;
import com.investorhub.investor.Investor;
import com.investorhub.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "leads")
public class Lead extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "assigned_sales_user_id")
    private User assignedSalesUser;

    @ManyToOne
    @JoinColumn(name = "converted_investor_id")
    private Investor convertedInvestor;

    @Column(name = "first_name", nullable = false, length = 100)
    @NotBlank
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    @NotBlank
    private String lastName;

    @Column(name = "email", nullable = false, length = 320)
    @Email
    @NotBlank
    private String email;

    @Column(name = "phone", length = 32)
    private String phone;

    @Column(name = "source", nullable = false, length = 64)
    @NotBlank
    private String source;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private LeadStatus status = LeadStatus.NEW;

    @Column(name = "consent_marketing", nullable = false)
    private boolean consentMarketing;

    protected Lead() {
    }

    public Lead(String firstName, String lastName, String email, String phone, String source, boolean consentMarketing) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.source = source;
        this.consentMarketing = consentMarketing;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getSource() { return source; }
    public LeadStatus getStatus() { return status; }
    public boolean hasMarketingConsent() { return consentMarketing; }
    public User getAssignedSalesUser() { return assignedSalesUser; }
    public Investor getConvertedInvestor() { return convertedInvestor; }

    public void convertTo(Investor investor) {
        this.convertedInvestor = investor;
        this.status = LeadStatus.CONVERTED;
    }
}

