package com.example.artgallerybackend.controller;

import com.example.artgallerybackend.model.Artwork;
import com.example.artgallerybackend.model.User;
import com.example.artgallerybackend.service.ArtworkService;
import com.example.artgallerybackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/artworks")
public class ArtworkController {

    @Autowired
    private ArtworkService artworkService;

    @Autowired
    private UserService userService;

    @GetMapping
    public List<Artwork> getAllArtworks() {
        return artworkService.getAllArtworks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artwork> getArtworkById(@PathVariable Long id) {
        return artworkService.getArtworkById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Artwork> createArtwork(
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("price") BigDecimal price,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "frameType", required = false) String frameType,
            @RequestParam(value = "medium", required = false) String medium,
            @RequestParam(value = "dimensions", required = false) String dimensions,
            @RequestParam(value = "status", required = false, defaultValue = "available") String status,
            @RequestParam(value = "image", required = false) MultipartFile image,
            Authentication authentication) throws IOException {

        String email = authentication.getName();
        System.out.println("[ArtworkController] createArtwork called by " + email + " authorities=" + authentication.getAuthorities());
        User artist = userService.findByEmail(email).orElseThrow();

        Artwork artwork = new Artwork();
        artwork.setTitle(title);
        artwork.setDescription(description);
        artwork.setPrice(price);
        artwork.setCategory(category);
        artwork.setFrameType(frameType);
        artwork.setMedium(medium);
        artwork.setDimensions(dimensions);
        artwork.setStatus(status);
        if (image != null) {
            artwork.setImage(image.getBytes());
            artwork.setImageType(image.getContentType());
        }
        artwork.setArtist(artist);

        Artwork savedArtwork = artworkService.createArtwork(artwork);
        return ResponseEntity.ok(savedArtwork);
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getArtworkImage(@PathVariable Long id) {
        Artwork artwork = artworkService.getArtworkById(id).orElseThrow();
        if (artwork.getImage() == null || artwork.getImageType() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(artwork.getImageType()))
                .body(artwork.getImage());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ARTIST') or hasRole('ADMIN')")
    public ResponseEntity<Void> deleteArtwork(@PathVariable Long id) {
        artworkService.deleteArtwork(id);
        return ResponseEntity.noContent().build();
    }
}