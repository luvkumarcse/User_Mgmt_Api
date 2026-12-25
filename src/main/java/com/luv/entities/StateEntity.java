package com.luv.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="state_master")
@Data
public class StateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer stateId;
    private String stateName;

    @ManyToOne
    @JoinColumn(name="country_id")
    private CountryEntity country;

}
