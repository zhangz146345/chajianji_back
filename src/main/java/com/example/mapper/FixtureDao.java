package com.example.mapper;

import com.example.entity.Fixture;
import com.example.entity.FixtureExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FixtureDao {
    long countByExample(FixtureExample example);

    int deleteByExample(FixtureExample example);

    int deleteByPrimaryKey(String fixturename);

    int insert(Fixture record);

    int insertSelective(Fixture record);

    List<Fixture> selectByExample(FixtureExample example);

    Fixture selectByPrimaryKey(String fixturename);

    int updateByExampleSelective(@Param("record") Fixture record, @Param("example") FixtureExample example);

    int updateByExample(@Param("record") Fixture record, @Param("example") FixtureExample example);

    int updateByPrimaryKeySelective(Fixture record);

    int updateByPrimaryKey(Fixture record);

    List<Fixture> selectAll();

    int insertByFixture(Fixture fixture);

    List<Fixture> selectByType(String fixturetype);

}