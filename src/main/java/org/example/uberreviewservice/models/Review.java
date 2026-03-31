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
@Inheritance(strategy = InheritanceType.JOINED) // in this table per class strategy, each class in the inheritance hierarchy is mapped to its own database table, and the tables are joined together using a common primary key. This allows for more efficient querying and better performance when working with large datasets, as it avoids the need for complex joins and can take advantage of database indexing to optimize query performance.
public class Review extends BaseModel {



    @Column(nullable = false)
    private String content;

    String rating;


}
