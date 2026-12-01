package com.vcube.moviebookingapp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.moviebookingapp01.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

}
