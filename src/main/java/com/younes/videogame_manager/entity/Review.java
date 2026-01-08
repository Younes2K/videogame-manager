package com.younes.videogame_manager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String authorName;
    
    @Column(nullable = false)
    private int rating;
    
    @Column(length = 1000)
    private String comment;
    
    private Date date;
    
    @ManyToOne
    @JoinColumn(name = "videogame_id", nullable = false)
    @JsonIgnore
    private VideoGame videoGame;
}
