package com.example.mapper;

import com.example.entity.Gripper;
import com.example.entity.GripperExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GripperDao {
    long countByExample(GripperExample example);

    int deleteByExample(GripperExample example);

    int deleteByPrimaryKey(String grippername);

    int insert(Gripper record);

    int insertSelective(Gripper record);

    List<Gripper> selectByExampleWithBLOBs(GripperExample example);

    List<Gripper> selectByExample(GripperExample example);

    Gripper selectByPrimaryKey(String grippername);

    int updateByExampleSelective(@Param("record") Gripper record, @Param("example") GripperExample example);

    int updateByExampleWithBLOBs(@Param("record") Gripper record, @Param("example") GripperExample example);

    int updateByExample(@Param("record") Gripper record, @Param("example") GripperExample example);

    int updateByPrimaryKeySelective(Gripper record);

    int updateByPrimaryKeyWithBLOBs(Gripper record);

    int updateByPrimaryKey(Gripper record);

    List<Gripper> selectAll();

    int insertByGripper(Gripper gripper);

    int updatemathchbygrippername(String gripperName);
}