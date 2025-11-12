package com.Store.Ecommerce.project.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="country")
@Data
public class Country {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="code")
    private String code;

    @Column(name="name")
    private String name;

    //setting-up oneTomany with the States
    @OneToMany(mappedBy="country")
    //To get the only countries without the states we can use the
    //@JsonIgnore
    private List<State> states;

}
