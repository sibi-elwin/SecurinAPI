package org.example.securinplacementproject.DTO;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class RecipeResponse {

    private Map<String,RecipeWrapper> list;

}
