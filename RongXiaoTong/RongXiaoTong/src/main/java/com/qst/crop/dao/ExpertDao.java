package com.qst.crop.dao;

import com.qst.crop.entity.Expert;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ExpertDao {

    int deleteByPrimaryKey(String userName);

    int insertSelective(Expert record);

    Expert selectByPrimaryKey(String userName);

    int updateByPrimaryKeySelective(Expert record);

    List<Expert> selectAllExpert();

    List<Expert> selectAllByKeys(@Param("keys")String keys);

}