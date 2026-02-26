package org.example.securinplacementproject.DTO;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import lombok.Data;
import org.example.securinplacementproject.Model.NutrientEntity;

@Data
public class RecipeWrapper {

    private String title;

    private String cuisine;

    private Double rating;

    @JsonProperty("prep_time")
    private Integer prepTime;

    @JsonProperty("cook_time")
    private Integer cookTime;


    @JsonProperty("total_time")
    private Integer totalTime;

    private String description;

    private String serves;

    private NutrientWrapper nutrients;


}
