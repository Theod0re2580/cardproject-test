package com.jang.cardexample.dao;

import com.jang.cardexample.dto.CardDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface RecommendQueryDao {
    List<CardDto> findTopRecommendedCards(@Param("limit") int limit);
}