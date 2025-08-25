package com.qst.crop.service;

import com.qst.crop.entity.Discuss;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DiscussService {

    void add(Discuss discuss);

    List<Discuss> selectByKnowledgeId(Integer knowledgeId);

}
