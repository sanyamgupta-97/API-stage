package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.SubCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SubCategoryRepository extends JpaRepository<SubCategoryEntity,Integer> {
    
    @Query(value = "select * from sub_category_master scm where category_id =?1 order by sub_category_name", nativeQuery = true)
    public List<SubCategoryEntity> findAllByCategoryId(Long categoryId);

   public void deleteBySubCategoryId(Long subCategoryId);
}
