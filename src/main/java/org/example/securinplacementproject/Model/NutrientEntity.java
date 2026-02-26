package org.example.securinplacementproject.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class NutrientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    @Column(name="calories")
    private String calories;

    @Column(name="carbohydrate_content")
    private String carbohydrateContent;

    @Column(name="protein_content")
    private String proteinContent;

    @Column(name="fat_content")
    private String fatContent;

    @OneToOne
    @JoinColumn(name="recipe_id")
    @JsonBackReference
    private RecipeEntity recipe;
}
