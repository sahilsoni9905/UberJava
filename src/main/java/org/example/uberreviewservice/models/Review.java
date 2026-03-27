package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

// Above 5 annotations are from Lombok library, which is used to reduce boilerplate code in Java classes.
// Getter and Setter annotations automatically generate getter and setter methods for all fields in the class.
// Builder annotation allows for the use of the builder pattern to create instances of the class.
// NoArgsConstructor and AllArgsConstructor annotations generate a no-argument constructor and an all-

@Entity  // this annotation indicates that the class 'Review' is a JPA entity, which means it will be mapped to a database table
@Table(name = "reviews") // this annotation specifies the name of the database table that will be used to store instances of the 'Review' entity
public class Review {

    @Id // this annotation indicates that the field 'id' is the primary key of the entity
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // this annotation specifies that the value of 'id' will be generated automatically using a sequence strategy, which is a common way to generate unique identifiers in databases
    private Long id;

    @Column(nullable = false)
    private String content;

    String rating;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP) // this annotation specifies that the field 'createdAt' should be treated as a timestamp in the database, which means it will store both date and time information
    Date createdAt;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP) // this annotation specifies that the field 'createdAt' should be treated as a timestamp in the database, which means it will store both date and time information
    Date updatedAt;

    @PrePersist
    protected void onCreate() {
        Date now = new Date();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Date();
    }
}
