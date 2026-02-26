package org.example.securinplacementproject.Controller;

import lombok.RequiredArgsConstructor;
import org.example.securinplacementproject.DTO.RecipeWrapper;
import org.example.securinplacementproject.Model.RecipeEntity;
import org.example.securinplacementproject.Service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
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

    public RecipeEntity addRecipe(@RequestBody RecipeWrapper r){
        return service.addRecipe(r);
    }

    @GetMapping("/all")
    public List<RecipeEntity> getAll(){
        return service.getAll();
    }

    @GetMapping("/all/sortByRating")
    public List<RecipeEntity> getAllByRatings(@RequestParam int limit){
        return service.getAllByRatings(limit);
    }
}
