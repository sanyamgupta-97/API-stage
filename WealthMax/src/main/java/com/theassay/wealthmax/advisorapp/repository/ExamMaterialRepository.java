package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.theassay.wealthmax.advisorapp.enity.ExamMaterialEntity;



public interface ExamMaterialRepository extends JpaRepository<ExamMaterialEntity,Long>{

    @Query(value = "select * from exam_material where exam_id = ?1 and exam_material_type = ?2 order by id",nativeQuery = true)
    List<ExamMaterialEntity> findMaterialById(Long examId,int examMaterialType);


    @Query(value = "select exam_material from exam_material where exam_id = ?1 and exam_material_type = ?2 order by id",nativeQuery = true)
    List<ExamMaterialEntity> findOnlyMaterialsById(Long examId,int examMaterialType);

    //List<ExamMaterialEntity> findAllExamMaterials();

   ExamMaterialEntity findCpdMaterialById(Long id);
}
