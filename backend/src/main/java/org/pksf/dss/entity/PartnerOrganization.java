package org.pksf.dss.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "partner_organizations")
public class PartnerOrganization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 50)
    private String division;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDivision() {
        return division;
    }

    public boolean isActive() {
        return active;
    }
}
