package org.example.uberreviewservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity  // this annotation indicates that the class 'Review' is a JPA entity, which means it will be mapped to a database table
public class Review {

    @Id // this annotation indicates that the field 'id' is the primary key of the entity
    private Long id;
}
