package com.marwan.ledger.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
@Entity
@Table	(name = "accounts")
public class Account {
@Id
//@GeneratedValue(strategy = GenerationType.IDENTITY)//identity to that the database counts up on its own, and generated value so that the database generates on its  own. couldve done it myself but its better for bugs incase 2 persons sharesame id. but counting up byitself might be a security risk because attacker knows an id exists if they have one. if attacked knows id 4 exists then he knows 3 and 2 exist.could also leak information on how many users exist.u know what ignore this imma change it rn to UUID.
//private Long id;
@GeneratedValue(strategy = GenerationType.UUID)   // was IDENTITY
private UUID id;
@Column(nullable = false)//owner cant be null value. second layer protection. 
private String ownerName;
@Column(nullable = false, length=3)
private String currency; //so like USD,EUR,LBP, and so on
@Column(nullable = false)
private long balance; 

protected Account(){}
public Account(String ownerName, String currency){
    this.ownerName = ownerName;
    this.currency = currency;
    this.balance = 0;
}
public void deposit(long amount){
    if (amount <= 0){
        throw new IllegalArgumentException("Deposit amount must be positive");
    }
    this.balance += amount;
}

public UUID getId() { return id; }
public String getOwnerName() { return ownerName; }
public String getCurrency() { return currency; }
public long getBalance() { return balance; }	
}
