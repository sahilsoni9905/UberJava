package org.example.uberreviewservice.Repositories;

import org.example.uberreviewservice.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking , Long> {
}
