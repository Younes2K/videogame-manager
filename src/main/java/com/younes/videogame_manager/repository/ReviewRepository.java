package com.younes.videogame_manager.repository;

import com.younes.videogame_manager.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    List<Review> findByVideoGameId(Long videoGameId);
}
