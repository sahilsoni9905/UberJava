package org.example.uberreviewservice.Repositories;

import org.example.uberreviewservice.models.Review;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // this annotation indicates that the class 'ReviewRepository' is a Spring Data repository, which means it will be used to perform database operations related to the 'Review' entity. It also allows Spring to automatically detect and configure the repository during component scanning.

// we change class to interface because Spring Data JPA provides a set of pre-defined methods for performing common database operations, such as saving, finding, and deleting entities. By extending the JpaRepository interface, we can take advantage of these methods without having to implement them ourselves. This allows us to focus on defining custom queries and business logic specific to our application, rather than worrying about the underlying database interactions.
// and the class cant be instantiated because it is an interface, which means it cannot be directly instantiated. Instead, Spring Data JPA will automatically create a proxy implementation of the interface at runtime, which will handle the actual database operations based on the methods defined in the interface and the underlying JPA implementation.
public interface ReviewRepository extends JpaRepository<Review , Long> { // this jpa repository provides a set of pre-defined methods for performing common database operations, such as saving, finding, and deleting entities. By extending the JpaRepository interface, we can take advantage of these methods without having to implement them ourselves. This allows us to focus on defining custom queries and business logic specific to our application, rather than worrying about the underlying database interactions.


}
