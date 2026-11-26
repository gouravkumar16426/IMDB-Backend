package com.example.IMDB.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.example.IMDB.entity.enums.Role;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

   @Enumerated(EnumType.STRING)
@Column(nullable = false, columnDefinition = "varchar(255) default 'USER'")
private Role role = Role.USER;

    private Integer age;
}