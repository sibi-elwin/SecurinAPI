package org.example.securinplacementproject.Repository;


import org.example.securinplacementproject.Model.RecipeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<RecipeEntity,Integer> {


    @Query(value="select * from recipe_entity order by rating DESC limit :setLimit ",nativeQuery = true)
    public List<RecipeEntity> getByRating(@Param("setLimit") int setLimit);


}
