package com.AppliBanque.Appli.infrastructure.driven.jpa.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    private String id;

    @Column(name = "login", length = 100,  unique = true)
    private String login;

    @Column(name= "password", length= 255)
    private String password;

    @Column(name = "client_id", length = 26)
    private String clientId;
}
