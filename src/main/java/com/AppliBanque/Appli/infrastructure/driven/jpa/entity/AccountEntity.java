package com.AppliBanque.Appli.infrastructure.driven.jpa.entity;

import com.AppliBanque.Appli.domain.model.Account;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountEntity {

    @Id
    private String id;

    @Column(name = "owner_id", length = 26)
    private String ownerId;

    @Column(name = "balance")
    private double balance;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", length = 50)
    private Account.TypeCompte type;

    @Column(name = "name", length = 50)
    private String name;


}
