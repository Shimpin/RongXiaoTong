package com.qst.crop.dao;

import com.qst.crop.entity.Discuss;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DiscussDao {

    int insertSelective(Discuss record);

    List<Discuss> selectByKnowledgeId(@Param("knowledgeId") Integer knowledgeId);

}
