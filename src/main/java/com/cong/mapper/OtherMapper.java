package com.cong.mapper;

import com.cong.pojo.Other;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OtherMapper {
    List<Other> findAll();

    Boolean deleteById(Integer id);

    Boolean addOther(Other other);
}
