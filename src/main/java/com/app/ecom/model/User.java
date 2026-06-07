package com.app.ecom.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
// Usually we reran the project and then again added the data manually.
@Entity(name = "user_table") // But now using entity we can create an Entity which can store the data.
public class User {
    @Id //We are telling that this is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //It will automatically generate primary key
                                                        // irrespective of whether we provide id or not.
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role = UserRole.ADMIN;


    //we are establishing a one to one relationship between user and address.
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Instead of manually declaring constructors we can use lombok.
    // add two annotations above named NoArgsConstructor(for empty constructor).
    // and AllArgsConstructor (for id,name,etc.)

//    public User() {
//    } //It is requirement of JPA to have a default constructor.
//
//    public User(Long id, String firstName, String lastName) {
//        this.id = id;
//        this.firstName = firstName;
//        this.lastName = lastName;
//    }
}
