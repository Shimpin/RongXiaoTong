package com.qst.crop.dao;

import com.qst.crop.entity.Knowledge;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface KnowledgeDao{

    Knowledge selectByPrimaryKey(Integer id);

    List<Knowledge> selectAllByKeys(@Param("keys")String keys);

    List<Knowledge> selectAll();

    int insertSelective(Knowledge knowledge);

    int updateByPrimaryKeySelective(Knowledge knowledge);

    int deleteByPrimaryKey(Integer id);

    List<Knowledge> selectByExample(@Param("name")String name);
}