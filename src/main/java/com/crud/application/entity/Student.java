package com.crud.application.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;


@Entity
@Table(name="students")
@Data
//@Getter
//@Setter
@NoArgsConstructor

public class Student {

    @Id
    // @Column(name="ID") //used for giving column name in database
    @GeneratedValue
    private int id;
    private String name;
    @Column(nullable = false, unique = true)
    private String email;
    private int age;

//    @OneToMany(cascade = CascadeType.ALL)
//    @JoinColumn(name = "fk_add_id")
//    private List<Address> address; // you can also use Set instead of List

//@OneToOne(cascade = CascadeType.ALL)
//@JoinColumn(name = "fk_add_id")
//private Address address;

}
