package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.LibraryDocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibraryDocumentRepository extends JpaRepository<LibraryDocumentEntity,Integer> {

    public List<LibraryDocumentEntity> findAll();

    @Query(value="select cast(json_agg(outobj) as varchar) as details from (\n" +
            "SELECT distinct a.document_id, b.category_name, c.sub_category_name, d.topic_name, a.document, a.file_name, a.key_words, a.short_description,  a.title \n" +
            "FROM library_document_master a\n" +
            "left join category_master b on a.category_id  = b.category_id \n" +
            "left join sub_category_master c on a.sub_category_id = c.sub_category_id \n" +
            "left join topic_master d on a.topic_id = d.topic_id ) as outobj ", nativeQuery = true)
    public String getLibraryDocuments();

    void deleteBydocumentId(Long documentId);

    @Query(value= "select * from library_document_master ldm  where sub_category_id =?1 and topic_id = 0", nativeQuery = true)
    public List<LibraryDocumentEntity> findBySubCategoryId(Long subCategoryId);


    @Query(value= "select * from library_document_master ldm where category_id =?1 and sub_category_id = 0", nativeQuery = true)
    public List<LibraryDocumentEntity> findByCategoryId(Long categoryId);

    @Query(value= "select * from library_document_master ldm where topic_id =?1 ", nativeQuery = true)
    public List<LibraryDocumentEntity> findByTopicId(Long topidId);

    
    @Query(value= "select * from library_document_master ldm  where sub_category_id =?1 and material_type= ?2 and topic_id = 0", nativeQuery = true)
    public List<LibraryDocumentEntity> findVideoBySubCategoryId(Long subCategoryId,int materialType);


    @Query(value= "select * from library_document_master ldm where category_id =?1 and material_type = ?2 and sub_category_id = 0", nativeQuery = true)
    public List<LibraryDocumentEntity> findVideoByCategoryId(Long categoryId,int materialType);

    @Query(value= "select * from library_document_master ldm where topic_id =?1 and material_type = ?2 ", nativeQuery = true)
    public List<LibraryDocumentEntity> findVideoByTopicId(Long topidId,int materialType);

    LibraryDocumentEntity findLibraryDocumentBydocumentId(Long documentId);
    
    

}
