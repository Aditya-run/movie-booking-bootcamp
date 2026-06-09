package com.booking.movie.movie_booking.Repository;


import com.booking.movie.movie_booking.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

        }