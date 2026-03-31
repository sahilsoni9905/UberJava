package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;


@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends  BaseModel{

    // let understand cascade here with booking and review, when we create a booking and associate it with a review, we want the review to be automatically persisted in the database when we save the booking. Similarly, when we delete a booking, we want the associated review to be automatically removed from the database as well. By using cascade = {CascadeType.PERSIST , CascadeType.REMOVE}, we can achieve this behavior without having to manually manage the persistence and removal of the review entity. This helps to simplify our code and ensure that our data remains consistent.
    @OneToOne(cascade = {CascadeType.PERSIST , CascadeType.REMOVE}) // earlier it was giving error because the relationship between Booking and Review was not defined, so we added the @OneToOne annotation to specify that each Booking can have one Review associated with it. This allows us to establish a relationship between the two entities and avoid the error.
    private Review review;

    @Enumerated(value = EnumType.STRING) // this annotation is used to specify that the enum should be stored as a string in the database
    private BookingStatus bookingStatus;

    private Date startTime;

    private Date endTime;

    private  long totalDistance;

    @ManyToOne
    private Driver driver;

    @ManyToOne
    private Passenger passenger;
}
