package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {

    @Query(value = "select * from category_master cm order by category_name ", nativeQuery = true)
    public List<CategoryEntity> findAll();

    public void deleteByCategoryId(Long categoryId);
}
