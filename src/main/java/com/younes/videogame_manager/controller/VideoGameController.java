package com.younes.videogame_manager.controller;

import com.younes.videogame_manager.entity.VideoGame;
import com.younes.videogame_manager.repository.VideoGameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videogames")
@CrossOrigin(origins = "*")
public class VideoGameController {
    
    @Autowired
    private VideoGameRepository videoGameRepository;
    
    @GetMapping
    public List<VideoGame> getAllVideoGames() {
        return videoGameRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VideoGame> getVideoGameById(@PathVariable Long id) {
        return videoGameRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public VideoGame createVideoGame(@RequestBody VideoGame videoGame) {
        return videoGameRepository.save(videoGame);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VideoGame> updateVideoGame(@PathVariable Long id, @RequestBody VideoGame videoGameDetails) {
        return videoGameRepository.findById(id)
                .map(videoGame -> {
                    videoGame.setName(videoGameDetails.getName());
                    videoGame.setDescription(videoGameDetails.getDescription());
                    videoGame.setReleaseDate(videoGameDetails.getReleaseDate());
                    videoGame.setImage(videoGameDetails.getImage());
                    videoGame.setCategories(videoGameDetails.getCategories());
                    return ResponseEntity.ok(videoGameRepository.save(videoGame));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideoGame(@PathVariable Long id) {
        if (videoGameRepository.existsById(id)) {
            videoGameRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search/name")
    public List<VideoGame> searchByName(@RequestParam String name) {
        return videoGameRepository.findByNameContainingIgnoreCase(name);
    }
    
    @GetMapping("/search/category")
    public List<VideoGame> searchByCategory(@RequestParam String category) {
        return videoGameRepository.findByCategoriesNameIgnoreCase(category);
    }
}
