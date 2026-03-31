package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// we are just making abstract class so that no object of this class can be created and it can only be extended by other classes, which means that it will serve as a base class for other entities in our application, providing common fields and functionality that can be inherited by those entities. This allows us to avoid code duplication and promote code reuse across our application, while still maintaining a clear separation of concerns between different entities and their specific behaviors.
@MappedSuperclass // this annotaion tell jpa that it is not a table but it is a base class for other entities and the fields defined in this class will be inherited by the subclasses and mapped to the corresponding columns in the database tables of those subclasses.
public abstract class BaseModel {

    @Id // this annotation indicates that the field 'id' is the primary key of the entity
    @GeneratedValue(strategy = GenerationType.TABLE) // this annotation specifies that the value of 'id' will be generated automatically using a sequence strategy, which is a common way to generate unique identifiers in databases
    private Long id;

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
