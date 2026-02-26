package org.example.securinplacementproject.Controller;

import lombok.RequiredArgsConstructor;
import org.example.securinplacementproject.DTO.RecipeWrapper;
import org.example.securinplacementproject.Model.RecipeEntity;
import org.example.securinplacementproject.Service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class RecipeController {
    @Autowired
    private RecipeService service;

    @GetMapping("/trigger")
    public void trigger(){
        service.performParsing();

    }

    @PostMapping("/addRecipe")

    public ResponseEntity<RecipeWrapper> addRecipe(@RequestBody RecipeWrapper r){
        if(r.getPrepTime()==null || r.getCookTime()==null || r.getPrepTime()==null || r.getTitle()==null){
            return  ResponseEntity.internalServerError().build();
        }
        return  ResponseEntity.ok(r);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RecipeEntity>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/all/sortByRating")
    public ResponseEntity<List<RecipeEntity>> getAllByRatings(@RequestParam int limit){
        return ResponseEntity.ok(service.getAllByRatings(limit));
    }
}
