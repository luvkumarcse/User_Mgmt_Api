package com.luv.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="city_master")
@Data
public class CityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cityId;
    private String cityName;

    @ManyToOne
    @JoinColumn(name="state_id")
    private StateEntity state;
}
