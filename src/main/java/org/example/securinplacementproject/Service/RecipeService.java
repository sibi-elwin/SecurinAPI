package org.example.securinplacementproject.Service;


import lombok.RequiredArgsConstructor;
import org.example.securinplacementproject.DTO.NutrientWrapper;
import org.example.securinplacementproject.DTO.RecipeResponse;
import org.example.securinplacementproject.DTO.RecipeWrapper;
import org.example.securinplacementproject.DTO.ReponseWrappers;
import org.example.securinplacementproject.Model.NutrientEntity;
import org.example.securinplacementproject.Model.RecipeEntity;
import org.example.securinplacementproject.Repository.NutrientsRepository;
import org.example.securinplacementproject.Repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {
    @Autowired
    private RecipeRepository recipeRepository;
    @Autowired
    private NutrientsRepository nutrientsRepository;

    public void performParsing(){
        try{
        File file=new File("src/main/resources/recipeData.json");

        ObjectMapper objectMapper=new ObjectMapper();

        TypeReference<Map<String,RecipeWrapper>> typeReference = new TypeReference<Map<String,RecipeWrapper>>(){};


        Map<String,RecipeWrapper> mp=objectMapper.readValue(file,typeReference);
        for(Map.Entry<String,RecipeWrapper> m: mp.entrySet()){
            mapToEntity(m.getValue());
        }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    public void mapToEntity(RecipeWrapper data){
        RecipeEntity recipe=new RecipeEntity();
        NutrientEntity nutrients=new NutrientEntity();


        recipe.setTitle(data.getTitle());
        recipe.setCuisine(data.getCuisine());
        recipe.setRating(data.getRating());

        recipe.setPrepTime(data.getPrepTime() != null ? data.getPrepTime() : 0);
        int p=data.getPrepTime() != null ? data.getPrepTime() : 0;
        int c=data.getCookTime() != null ? data.getCookTime() : 0;
        recipe.setCookTime(data.getCookTime() != null ? data.getCookTime() : 0);
        recipe.setTotalTime((p+c));
        recipe.setDescription(data.getDescription());
        recipe.setServings(data.getServes());
        if(data.getNutrients()!=null){
        NutrientWrapper w=data.getNutrients();
        nutrients.setCalories(w.getCalories());
        nutrients.setCarbohydrateContent(w.getCarbohydrateContent());
        nutrients.setProteinContent(w.getProteinContent());
        nutrients.setFatContent(w.getFatContent());
        }

        recipe.setNutrients(nutrients);
        nutrients.setRecipe(recipe);
        recipeRepository.save(recipe);
        nutrientsRepository.save(nutrients);




    }

    public RecipeEntity addRecipe(RecipeWrapper r){
        RecipeEntity recipe=new RecipeEntity();
        recipe.setTitle(r.getTitle());
        recipe.setCuisine(r.getCuisine());
        recipe.setRating(r.getRating());
        recipe.setPrepTime(r.getPrepTime());
        recipe.setCookTime(r.getCookTime());
        recipe.setTotalTime((r.getPrepTime()+r.getCookTime()));
        recipe.setDescription(r.getDescription());
        recipe.setServings(r.getServes());

        NutrientEntity e=new NutrientEntity();
        e.setCalories(r.getNutrients().getCalories());
        e.setFatContent(r.getNutrients().getFatContent());
        e.setCarbohydrateContent(r.getNutrients().getCarbohydrateContent());
        e.setProteinContent(r.getNutrients().getProteinContent());

        recipe.setNutrients(e);
        recipeRepository.save(recipe);
        e.setRecipe(recipe);
        nutrientsRepository.save(e);




        return recipe;
    }
    public List<RecipeEntity> getAll(){
        return recipeRepository.findAll();
    }
    public List<RecipeEntity> getAllByRatings(int limit){
        return recipeRepository.getByRating(limit);
    }


}
