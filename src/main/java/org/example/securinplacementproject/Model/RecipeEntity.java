package org.example.securinplacementproject.Model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class RecipeEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int Id;

    @Column(name="title")
    private String title;

    @Column(name="cuisine")
    private String cuisine;

    @Column(name="rating")
    private Double rating;

    @Column(name="prep_time")
    private Integer prepTime;

    @Column(name="cook_time")
    private Integer cookTime;

    @Column(name="total_time")
    private Integer totalTime;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name="serves")
    private String servings;

    @OneToOne(mappedBy = "recipe",cascade = CascadeType.ALL)
    @JsonManagedReference
    private NutrientEntity nutrients;





}
