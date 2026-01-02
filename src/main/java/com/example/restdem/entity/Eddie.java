package com.example.restdem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "TEST_EDDIE", schema = "FORSOFT")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Eddie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer age;
    private Integer status;
}
