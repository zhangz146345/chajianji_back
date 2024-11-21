package com.example.mapper;

import com.example.entity.Chip;
import com.example.entity.ChipExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ChipDao {
    long countByExample(ChipExample example);

    int deleteByExample(ChipExample example);

    int deleteByPrimaryKey(String chipcode);

    int insert(Chip record);

    int insertSelective(Chip record);

    List<Chip> selectByExample(ChipExample example);

    Chip selectByPrimaryKey(String chipcode);

    int updateByExampleSelective(@Param("record") Chip record, @Param("example") ChipExample example);

    int updateByExample(@Param("record") Chip record, @Param("example") ChipExample example);

    int updateByPrimaryKeySelective(Chip record);

    int updateByPrimaryKey(Chip record);

    List<Chip> selectAll();

    int insertByChip(Chip chip);

    int updategripperfilebychipcode(Chip chip);

    int updatefixtureBychipcode(Chip chip);

}