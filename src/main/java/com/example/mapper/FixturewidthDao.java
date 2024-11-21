package com.example.mapper;

import com.example.entity.Fixturewidth;
import com.example.entity.FixturewidthExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FixturewidthDao {
    long countByExample(FixturewidthExample example);

    int deleteByExample(FixturewidthExample example);

    int deleteByPrimaryKey(Double width);

    int insert(Fixturewidth record);

    int insertSelective(Fixturewidth record);

    List<Fixturewidth> selectByExample(FixturewidthExample example);

    Fixturewidth selectByPrimaryKey(Double width);

    int updateByExampleSelective(@Param("record") Fixturewidth record, @Param("example") FixturewidthExample example);

    int updateByExample(@Param("record") Fixturewidth record, @Param("example") FixturewidthExample example);

    int updateByPrimaryKeySelective(Fixturewidth record);

    int updateByPrimaryKey(Fixturewidth record);

    List<Fixturewidth> selectAll();
}