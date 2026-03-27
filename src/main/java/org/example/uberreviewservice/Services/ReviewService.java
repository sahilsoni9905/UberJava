package org.example.uberreviewservice.Services;

import org.example.uberreviewservice.Repositories.ReviewRepository;
import org.example.uberreviewservice.models.Review;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class ReviewService implements CommandLineRunner {

    private ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Review review = Review.builder()
                .content("Great ridess!")
                .rating("7 stars")
                .build();

        reviewRepository.save(review); // this code execute sql query to save the review object to the database, and it will be executed when the application starts up, due to the implementation of CommandLineRunner interface. This allows us to initialize the database with some sample data or perform any necessary setup tasks when the application is launched.
    }
}
