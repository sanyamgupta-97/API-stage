package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.TopicEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TopicRepository extends JpaRepository<TopicEntity,Integer> {

    @Query(value = "select  * from topic_master tm where sub_category_id =?1 order by topic_name", nativeQuery = true)
    public List<TopicEntity> findAllBySubCategoryId(Long subCategoryId);

    public void deleteByTopicId(Long topicId);
}
