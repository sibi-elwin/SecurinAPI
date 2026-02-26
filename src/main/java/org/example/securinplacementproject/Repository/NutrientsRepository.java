package org.example.securinplacementproject.Repository;


import org.example.securinplacementproject.Model.NutrientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutrientsRepository extends JpaRepository<NutrientEntity,Integer> {

}
